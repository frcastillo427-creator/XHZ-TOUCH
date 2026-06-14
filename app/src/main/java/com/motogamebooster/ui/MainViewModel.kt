package com.motogamebooster.ui

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.motogamebooster.service.CommandResult
import com.motogamebooster.service.ShizukuExecutor
import com.motogamebooster.utils.AdbCommand
import com.motogamebooster.utils.AdbCommands
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    val isShizukuAvailable = mutableStateOf(false)
    val hasPermission = mutableStateOf(false)
    val isRunning = mutableStateOf(false)
    val progress = mutableStateOf(0f)
    val currentCategory = mutableStateOf("")
    val statusMessage = mutableStateOf("Ready to optimize")
    val results = mutableStateOf<Map<String, List<Pair<AdbCommand, CommandResult>>>>(emptyMap())
    val successCount = mutableStateOf(0)
    val failCount = mutableStateOf(0)

    // Category toggle states
    val categoryStates = mutableStateOf(
        mapOf(
            "Touch Latency Reduction" to true,
            "Fluidity & Animations" to true,
            "Touch & Mouse Sensitivity" to true,
            "Vibration Removal" to true,
            "GPU Optimization" to true,
            "CPU Optimization" to true,
            "Memory Optimization" to true,
            "Network Optimization" to true,
            "Motorola-Specific" to true,
        )
    )

    fun checkShizukuStatus() {
        isShizukuAvailable.value = ShizukuExecutor.isShizukuAvailable()
        hasPermission.value = ShizukuExecutor.hasShizukuPermission()
    }

    fun requestPermission() {
        ShizukuExecutor.requestPermission()
    }

    fun toggleCategory(category: String) {
        val current = categoryStates.value.toMutableMap()
        current[category] = !(current[category] ?: true)
        categoryStates.value = current
    }

    fun applyOptimizations() {
        viewModelScope.launch {
            isRunning.value = true
            successCount.value = 0
            failCount.value = 0
            progress.value = 0f
            statusMessage.value = "Applying optimizations..."

            val enabledCategories = AdbCommands.getCommandsByCategory()
                .filter { (category, _) -> categoryStates.value[category] == true }

            val allResults = ShizukuExecutor.executeAllOptimizations(enabledCategories) { category, current, total ->
                currentCategory.value = category
                progress.value = current.toFloat() / total.toFloat()
            }

            results.value = allResults

            var success = 0
            var fail = 0
            allResults.values.forEach { categoryResults ->
                categoryResults.forEach { (_, result) ->
                    if (result.success) success++ else fail++
                }
            }

            successCount.value = success
            failCount.value = fail
            isRunning.value = false
            statusMessage.value = "Optimization complete! $success succeeded, $fail failed"
        }
    }

    fun applyCategory(category: String) {
        viewModelScope.launch {
            isRunning.value = true
            statusMessage.value = "Applying $category..."
            currentCategory.value = category

            val commands = AdbCommands.getCommandsByCategory()[category] ?: return@launch
            val categoryResults = ShizukuExecutor.executeCommands(commands)

            val currentResults = results.value.toMutableMap()
            currentResults[category] = categoryResults
            results.value = currentResults

            val success = categoryResults.count { it.second.success }
            val fail = categoryResults.count { !it.second.success }

            isRunning.value = false
            statusMessage.value = "$category: $success succeeded, $fail failed"
        }
    }

    fun resetToDefaults() {
        viewModelScope.launch {
            isRunning.value = true
            statusMessage.value = "Restoring defaults..."

            val resetCommands = listOf(
                AdbCommand("settings put global window_animation_scale 1.0", "Restore window animation"),
                AdbCommand("settings put global transition_animation_scale 1.0", "Restore transition animation"),
                AdbCommand("settings put global animator_duration_scale 1.0", "Restore animator duration"),
                AdbCommand("settings put system haptic_feedback_enabled 1", "Restore haptic feedback"),
                AdbCommand("settings put system vibrate_when_ringing 1", "Restore vibrate when ringing"),
                AdbCommand("settings put system pointer_speed 0", "Reset pointer speed"),
                AdbCommand("settings put system peak_refresh_rate 60", "Reset refresh rate to 60Hz"),
                AdbCommand("settings put system min_refresh_rate 60", "Reset min refresh rate"),
                AdbCommand("settings put global force_gpu_rendering 0", "Disable forced GPU rendering"),
                AdbCommand("settings put global low_power 0", "Disable low power mode"),
                AdbCommand("settings put global auto_sync 1", "Re-enable auto-sync"),
                AdbCommand("dumpsys deviceidle enable", "Re-enable Doze mode"),
            )

            ShizukuExecutor.executeCommands(resetCommands)

            isRunning.value = false
            statusMessage.value = "Defaults restored. Reboot recommended."
        }
    }
}
