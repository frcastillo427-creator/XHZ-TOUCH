package com.motogamebooster.service

import android.content.pm.PackageManager
import android.util.Log
import com.motogamebooster.utils.AdbCommand
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import rikka.shizuku.Shizuku
import rikka.shizuku.ShizukuRemoteProcess
import java.io.BufferedReader
import java.io.InputStreamReader

object ShizukuExecutor {

    private const val TAG = "ShizukuExecutor"
    private const val REQUEST_CODE = 1001

    fun isShizukuAvailable(): Boolean {
        return try {
            Shizuku.pingBinder()
        } catch (e: Exception) {
            Log.e(TAG, "Shizuku not available: ${e.message}")
            false
        }
    }

    fun hasShizukuPermission(): Boolean {
        return try {
            if (Shizuku.isPreV11()) {
                false
            } else {
                Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
            }
        } catch (e: Exception) {
            false
        }
    }

    fun requestPermission() {
        if (!Shizuku.isPreV11()) {
            Shizuku.requestPermission(REQUEST_CODE)
        }
    }

    suspend fun executeCommand(command: String): CommandResult {
        return withContext(Dispatchers.IO) {
            try {
                if (!isShizukuAvailable()) {
                    return@withContext CommandResult(
                        success = false,
                        output = "",
                        error = "Shizuku is not running. Please start Shizuku first."
                    )
                }

                if (!hasShizukuPermission()) {
                    return@withContext CommandResult(
                        success = false,
                        output = "",
                        error = "Shizuku permission not granted."
                    )
                }

                val process = Shizuku.newProcess(arrayOf("sh", "-c", command), null, null)
                val outputReader = BufferedReader(InputStreamReader(process.inputStream))
                val errorReader = BufferedReader(InputStreamReader(process.errorStream))

                val output = outputReader.readText()
                val error = errorReader.readText()
                val exitCode = process.waitFor()

                outputReader.close()
                errorReader.close()

                CommandResult(
                    success = exitCode == 0,
                    output = output.trim(),
                    error = error.trim()
                )
            } catch (e: Exception) {
                Log.e(TAG, "Error executing command: $command", e)
                CommandResult(
                    success = false,
                    output = "",
                    error = e.message ?: "Unknown error"
                )
            }
        }
    }

    suspend fun executeCommands(commands: List<AdbCommand>): List<Pair<AdbCommand, CommandResult>> {
        val results = mutableListOf<Pair<AdbCommand, CommandResult>>()
        for (cmd in commands) {
            val result = executeCommand(cmd.command)
            results.add(cmd to result)
            Log.d(TAG, "${cmd.description}: ${if (result.success) "OK" else "FAILED - ${result.error}"}")
        }
        return results
    }

    suspend fun executeAllOptimizations(
        categories: Map<String, List<AdbCommand>>,
        onProgress: (category: String, current: Int, total: Int) -> Unit
    ): Map<String, List<Pair<AdbCommand, CommandResult>>> {
        val allResults = mutableMapOf<String, List<Pair<AdbCommand, CommandResult>>>()
        val totalCommands = categories.values.sumOf { it.size }
        var currentCommand = 0

        for ((category, commands) in categories) {
            val categoryResults = mutableListOf<Pair<AdbCommand, CommandResult>>()
            for (cmd in commands) {
                currentCommand++
                onProgress(category, currentCommand, totalCommands)
                val result = executeCommand(cmd.command)
                categoryResults.add(cmd to result)
            }
            allResults[category] = categoryResults
        }

        return allResults
    }
}

data class CommandResult(
    val success: Boolean,
    val output: String,
    val error: String
)
