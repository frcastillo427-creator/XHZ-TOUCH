package com.motogamebooster.ui

import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.motogamebooster.ui.theme.MotoGameBoosterTheme
import rikka.shizuku.Shizuku

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    private val permissionResultListener =
        Shizuku.OnRequestPermissionResultListener { requestCode, grantResult ->
            if (requestCode == 1001) {
                viewModel.hasPermission.value = grantResult == PackageManager.PERMISSION_GRANTED
            }
        }

    private val binderReceivedListener = Shizuku.OnBinderReceivedListener {
        viewModel.checkShizukuStatus()
    }

    private val binderDeadListener = Shizuku.OnBinderDeadListener {
        viewModel.isShizukuAvailable.value = false
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Shizuku.addRequestPermissionResultListener(permissionResultListener)
        Shizuku.addBinderReceivedListenerSticky(binderReceivedListener)
        Shizuku.addBinderDeadListener(binderDeadListener)

        viewModel.checkShizukuStatus()

        setContent {
            MotoGameBoosterTheme {
                MainScreen(viewModel = viewModel)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        Shizuku.removeRequestPermissionResultListener(permissionResultListener)
        Shizuku.removeBinderReceivedListener(binderReceivedListener)
        Shizuku.removeBinderDeadListener(binderDeadListener)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MainViewModel) {
    val isShizukuAvailable by viewModel.isShizukuAvailable
    val hasPermission by viewModel.hasPermission
    val isRunning by viewModel.isRunning
    val progress by viewModel.progress
    val statusMessage by viewModel.statusMessage
    val currentCategory by viewModel.currentCategory
    val categoryStates by viewModel.categoryStates
    val successCount by viewModel.successCount
    val failCount by viewModel.failCount

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Moto Game Booster",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A2E),
                    titleContentColor = Color.White
                ),
                actions = {
                    IconButton(onClick = { viewModel.checkShizukuStatus() }) {
                        Icon(Icons.Default.Refresh, "Refresh", tint = Color.White)
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF1A1A2E), Color(0xFF16213E))
                    )
                )
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Status Card
            item {
                StatusCard(
                    isShizukuAvailable = isShizukuAvailable,
                    hasPermission = hasPermission,
                    onRequestPermission = { viewModel.requestPermission() }
                )
            }

            // Progress Section
            if (isRunning) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F3460))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                currentCategory,
                                color = Color.White,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = Color(0xFF00D4AA),
                                trackColor = Color(0xFF2A2A4A)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                "${(progress * 100).toInt()}%",
                                color = Color(0xFF00D4AA),
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            // Status Message
            item {
                Text(
                    statusMessage,
                    color = Color(0xFF00D4AA),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Results summary
            if (successCount > 0 || failCount > 0) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ResultChip(
                            label = "Success",
                            count = successCount,
                            color = Color(0xFF00D4AA)
                        )
                        ResultChip(
                            label = "Failed",
                            count = failCount,
                            color = Color(0xFFFF6B6B)
                        )
                    }
                }
            }

            // Action Buttons
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { viewModel.applyOptimizations() },
                        modifier = Modifier.weight(1f),
                        enabled = hasPermission && !isRunning,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF00D4AA)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Speed, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("BOOST", fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = { viewModel.resetToDefaults() },
                        modifier = Modifier.weight(1f),
                        enabled = hasPermission && !isRunning,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color(0xFFFF6B6B)
                        )
                    ) {
                        Icon(Icons.Default.RestartAlt, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("RESET")
                    }
                }
            }

            // Divider
            item {
                HorizontalDivider(color = Color(0xFF2A2A4A), thickness = 1.dp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "OPTIMIZATION CATEGORIES",
                    color = Color(0xFF888888),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }

            // Category Cards
            val categories = listOf(
                Triple("Touch Latency Reduction", Icons.Default.TouchApp, "Eliminates touch input delays"),
                Triple("Fluidity & Animations", Icons.Default.Animation, "Removes animations, increases smoothness"),
                Triple("Touch & Mouse Sensitivity", Icons.Default.Sensors, "Maximum touch & pointer sensitivity"),
                Triple("Vibration Removal", Icons.Default.VibrationOutlined, "Removes ALL vibrations completely"),
                Triple("GPU Optimization", Icons.Default.Memory, "Forces GPU rendering, optimizes cache"),
                Triple("CPU Optimization", Icons.Default.DeveloperMode, "Performance governor, disable throttling"),
                Triple("Memory Optimization", Icons.Default.Storage, "Frees RAM, kills background apps"),
                Triple("Network Optimization", Icons.Default.Wifi, "Low-latency network settings"),
                Triple("Motorola-Specific", Icons.Default.PhoneAndroid, "Moto Display, Actions, edge rejection"),
            )

            items(categories) { (name, icon, description) ->
                CategoryCard(
                    name = name,
                    icon = icon,
                    description = description,
                    isEnabled = categoryStates[name] ?: true,
                    onToggle = { viewModel.toggleCategory(name) },
                    onApply = { viewModel.applyCategory(name) },
                    hasPermission = hasPermission,
                    isRunning = isRunning
                )
            }

            // Bottom spacing
            item { Spacer(modifier = Modifier.height(32.dp)) }
        }
    }
}

@Composable
fun StatusCard(
    isShizukuAvailable: Boolean,
    hasPermission: Boolean,
    onRequestPermission: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F3460))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "Shizuku Status",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    if (isShizukuAvailable) Icons.Default.CheckCircle else Icons.Default.Error,
                    contentDescription = null,
                    tint = if (isShizukuAvailable) Color(0xFF00D4AA) else Color(0xFFFF6B6B)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    if (isShizukuAvailable) "Shizuku is running" else "Shizuku not detected",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    if (hasPermission) Icons.Default.CheckCircle else Icons.Default.Warning,
                    contentDescription = null,
                    tint = if (hasPermission) Color(0xFF00D4AA) else Color(0xFFFFAA00)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    if (hasPermission) "Permission granted" else "Permission needed",
                    color = Color.White
                )
            }

            if (!hasPermission && isShizukuAvailable) {
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = onRequestPermission,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00D4AA)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Grant Permission")
                }
            }

            if (!isShizukuAvailable) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Please install and start Shizuku app first",
                    color = Color(0xFFFF6B6B),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun CategoryCard(
    name: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    description: String,
    isEnabled: Boolean,
    onToggle: () -> Unit,
    onApply: () -> Unit,
    hasPermission: Boolean,
    isRunning: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isEnabled) Color(0xFF0F3460) else Color(0xFF1A1A2E)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Color(0xFF00D4AA))
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(name, color = Color.White, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                Text(description, color = Color(0xFF888888), fontSize = 11.sp)
            }
            Switch(
                checked = isEnabled,
                onCheckedChange = { onToggle() },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color(0xFF00D4AA),
                    checkedTrackColor = Color(0xFF00D4AA).copy(alpha = 0.3f)
                )
            )
            Spacer(Modifier.width(8.dp))
            IconButton(
                onClick = onApply,
                enabled = hasPermission && !isRunning && isEnabled
            ) {
                Icon(
                    Icons.Default.PlayArrow,
                    contentDescription = "Apply",
                    tint = if (hasPermission && isEnabled) Color(0xFF00D4AA) else Color(0xFF444444)
                )
            }
        }
    }
}

@Composable
fun ResultChip(label: String, count: Int, color: Color) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, color = color, fontSize = 12.sp)
            Spacer(Modifier.width(8.dp))
            Text(count.toString(), color = color, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}
