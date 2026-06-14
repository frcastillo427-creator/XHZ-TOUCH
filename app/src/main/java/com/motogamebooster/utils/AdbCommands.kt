package com.motogamebooster.utils

/**
 * EXHAUSTIVE collection of ALL ADB commands for gaming performance optimization on Motorola.
 * Total: 200+ commands covering every possible system tweak.
 * Organized by category: Touch Latency, Fluidity, Sensitivity, Vibration, GPU, CPU, Memory, Network, Motorola.
 */
object AdbCommands {

    // ==========================================
    // TOUCH LATENCY REDUCTION (ALL COMMANDS)
    // ==========================================
    val touchLatencyCommands = listOf(
        // === Settings System ===
        AdbCommand("settings put system pointer_location 0", "Disable pointer location overlay"),
        AdbCommand("settings put system show_touches 0", "Disable show touches indicator"),
        AdbCommand("settings put system palm_rejection 0", "Disable palm rejection"),
        AdbCommand("settings put system hover_enabled 0", "Disable hover events"),
        AdbCommand("settings put system double_tap_interval 100", "Reduce double tap interval to 100ms"),
        AdbCommand("settings put system multi_press_timeout 100", "Reduce multi-press timeout to 100ms"),
        AdbCommand("settings put system edge_touch_rejection 0", "Disable edge touch rejection"),
        AdbCommand("settings put system touch_blocking_period 0", "Set touch blocking period to 0"),
        AdbCommand("settings put system touch_debounce_time 0", "Set touch debounce time to 0"),
        AdbCommand("settings put system tap_to_wake 0", "Disable tap to wake (reduce accidental touch processing)"),

        // === Settings Secure ===
        AdbCommand("settings put secure touch_exploration_enabled 0", "Disable touch exploration"),
        AdbCommand("settings put secure long_press_timeout 100", "Reduce long press timeout to 100ms"),
        AdbCommand("settings put secure tap_duration_threshold 0", "Set tap duration threshold to 0ms"),
        AdbCommand("settings put secure key_repeat_delay 150", "Reduce key repeat delay to 150ms"),
        AdbCommand("settings put secure key_repeat_timeout 30", "Reduce key repeat timeout to 30ms"),
        AdbCommand("settings put secure gesture_navigation_delay 0", "Remove gesture navigation delay"),
        AdbCommand("settings put secure accessibility_touch_exploration_enabled 0", "Disable accessibility touch exploration"),
        AdbCommand("settings put secure touch_exploration_granted_accessibility_services 0", "Disable touch exploration services"),
        AdbCommand("settings put secure enabled_accessibility_services \"\"", "Clear accessibility services (reduce touch overhead)"),
        AdbCommand("settings put secure accessibility_display_magnification_enabled 0", "Disable magnification gesture"),

        // === Settings Global ===
        AdbCommand("settings put global input_dispatch_timeout 5000", "Set input dispatch timeout"),
        AdbCommand("settings put global pointer_location 0", "Disable global pointer location"),
        AdbCommand("settings put global touch_exploration_enabled 0", "Disable global touch exploration"),

        // === Input System Commands ===
        AdbCommand("cmd input set-touch-mode 0", "Disable touch filtering mode"),
        AdbCommand("wm density reset", "Reset display density (can improve touch accuracy)"),

        // === System Properties ===
        AdbCommand("setprop persist.sys.touch.pressure_scale 1.0", "Set touch pressure scale to 1.0"),
        AdbCommand("setprop persist.sys.touch.orientation_aware 0", "Disable orientation-aware touch"),
        AdbCommand("setprop persist.sys.touch.hovering 0", "Disable touch hovering"),
        AdbCommand("setprop persist.sys.input.touch_debounce 0", "Set input touch debounce to 0"),
        AdbCommand("setprop persist.sys.input.touch_slop 2", "Set touch slop to minimum (2px)"),
        AdbCommand("setprop persist.sys.input.touch_timeout 0", "Set touch timeout to 0"),
        AdbCommand("setprop persist.sys.input.resampling 0", "Disable input resampling"),
        AdbCommand("setprop persist.sys.input.prediction 0", "Disable input prediction"),
        AdbCommand("setprop persist.sys.input.batching_period 0", "Set input batching period to 0ms"),
        AdbCommand("setprop persist.sys.input.max_events_per_sec 500", "Increase max input events to 500/sec"),
        AdbCommand("setprop debug.input.abort_dispatch false", "Disable input dispatch abort"),
    )

    // ==========================================
    // FLUIDITY & ANIMATION OPTIMIZATION (ALL COMMANDS)
    // ==========================================
    val fluidityCommands = listOf(
        // === Animation Scale (Core) ===
        AdbCommand("settings put global window_animation_scale 0.0", "Disable window animations"),
        AdbCommand("settings put global transition_animation_scale 0.0", "Disable transition animations"),
        AdbCommand("settings put global animator_duration_scale 0.0", "Disable animator duration"),

        // === Refresh Rate ===
        AdbCommand("settings put system peak_refresh_rate 144", "Force peak refresh rate to 144Hz"),
        AdbCommand("settings put system min_refresh_rate 144", "Set minimum refresh rate to 144Hz"),
        AdbCommand("settings put system user_refresh_rate 144", "Set user preferred refresh rate to 144Hz"),
        AdbCommand("settings put system smooth_display 1", "Enable smooth display"),
        AdbCommand("settings put global refresh_rate_mode 0", "Set refresh rate mode to always max"),

        // === SurfaceFlinger Properties ===
        AdbCommand("setprop debug.sf.disable_backpressure 1", "Disable SurfaceFlinger backpressure"),
        AdbCommand("setprop debug.sf.enable_gl_backpressure 0", "Disable GL backpressure"),
        AdbCommand("setprop debug.sf.latch_unsignaled 1", "Enable unsignaled buffer latch"),
        AdbCommand("setprop debug.sf.early_phase_offset_ns 250000", "Set early phase offset to 250us"),
        AdbCommand("setprop debug.sf.early_gl_phase_offset_ns 250000", "Set early GL phase offset to 250us"),
        AdbCommand("setprop debug.sf.early_app_phase_offset_ns 250000", "Set early app phase offset to 250us"),
        AdbCommand("setprop debug.sf.phase_offset_threshold_for_next_vsync_ns 500000", "Set phase offset threshold 500us"),
        AdbCommand("setprop debug.sf.hw 1", "Enable SF hardware composition"),
        AdbCommand("setprop debug.sf.disable_client_composition_cache 0", "Enable client composition cache"),
        AdbCommand("setprop debug.sf.predict_hwc_composition_strategy 1", "Enable HWC composition prediction"),
        AdbCommand("setprop debug.sf.treat_170m_as_sRGB 1", "Optimize color space rendering"),
        AdbCommand("setprop debug.sf.frame_rate_multiple_threshold 0", "Set frame rate multiple threshold to 0"),

        // === EGL/OpenGL Properties ===
        AdbCommand("setprop debug.egl.swapinterval 0", "Disable VSync swap interval"),
        AdbCommand("setprop debug.egl.buffcount 2", "Set EGL buffer count to 2 (reduce latency)"),
        AdbCommand("setprop debug.gr.swapinterval 0", "Disable graphics swap interval"),
        AdbCommand("setprop debug.egl.hw 1", "Enable EGL hardware acceleration"),
        AdbCommand("setprop debug.egl.profiler 0", "Disable EGL profiler"),

        // === HWUI Rendering ===
        AdbCommand("setprop debug.hwui.render_dirty_regions false", "Disable dirty region rendering"),
        AdbCommand("setprop debug.hwui.show_dirty_regions false", "Hide dirty regions"),
        AdbCommand("setprop debug.hwui.skip_empty_damage true", "Skip empty damage rendering"),
        AdbCommand("setprop debug.hwui.use_buffer_age true", "Use buffer age optimization"),
        AdbCommand("setprop debug.hwui.force_dark false", "Disable forced dark mode rendering"),

        // === System Settings ===
        AdbCommand("settings put global force_hw_ui 1", "Force hardware UI rendering"),
        AdbCommand("settings put system smooth_scrolling 1", "Enable smooth scrolling"),
        AdbCommand("settings put global always_finish_activities 0", "Keep activities in memory"),
        AdbCommand("settings put system screen_off_timeout 1800000", "Set screen timeout to 30 min"),
        AdbCommand("settings put system accelerometer_rotation 0", "Lock screen rotation"),
        AdbCommand("settings put system power_sounds_enabled 0", "Disable power sounds"),
        AdbCommand("settings put system lockscreen_sounds_enabled 0", "Disable lockscreen sounds"),
        AdbCommand("settings put system charging_sounds_enabled 0", "Disable charging sounds"),
        AdbCommand("settings put global send_action_app_error 0", "Disable app error reports"),
        AdbCommand("settings put global activity_manager_constants max_cached_processes=64", "Increase cached processes to 64"),
        AdbCommand("settings put global fstrim_mandatory_interval 3600", "Set fstrim interval to 1h"),

        // === Performance Properties ===
        AdbCommand("setprop debug.performance.tuning 1", "Enable performance tuning"),
        AdbCommand("setprop video.accelerate.hw 1", "Enable hardware video acceleration"),
        AdbCommand("setprop persist.sys.scrollingcache 3", "Set scrolling cache to 3"),
        AdbCommand("setprop persist.sys.purgeable_assets 1", "Enable purgeable assets"),
        AdbCommand("setprop windowsmgr.max_events_per_sec 500", "Set max WM events to 500/sec"),
        AdbCommand("setprop ro.min_pointer_dur 1", "Set minimum pointer duration to 1ms"),
    )

    // ==========================================
    // TOUCH & MOUSE SENSITIVITY MAXIMUM (ALL COMMANDS)
    // ==========================================
    val sensitivityCommands = listOf(
        // === Pointer Speed Settings ===
        AdbCommand("settings put system pointer_speed 7", "Set pointer speed to maximum (7)"),
        AdbCommand("settings put system mouse_pointer_speed 7", "Set mouse pointer speed to maximum"),
        AdbCommand("settings put system trackpad_pointer_speed 7", "Set trackpad pointer speed to maximum"),

        // === Touch Sensitivity Settings ===
        AdbCommand("settings put system touch_sensitivity 1", "Enable enhanced touch sensitivity"),
        AdbCommand("settings put system high_touch_sensitivity 1", "Enable high touch sensitivity (gloves mode)"),
        AdbCommand("settings put system increase_touch_sensitivity 1", "Increase touch sensitivity"),
        AdbCommand("settings put system glove_mode 1", "Enable glove mode (max sensitivity)"),
        AdbCommand("settings put system cover_mode 1", "Enable screen cover sensitivity mode"),
        AdbCommand("settings put system stylus_sensitivity 1", "Enable high stylus sensitivity"),

        // === Pointer Acceleration ===
        AdbCommand("settings put system pointer_acceleration 0", "Disable pointer acceleration (raw input)"),
        AdbCommand("settings put system mouse_acceleration 0", "Disable mouse acceleration"),
        AdbCommand("settings put system trackpad_acceleration 0", "Disable trackpad acceleration"),
        AdbCommand("settings put system input_device_gain 10", "Set input device gain to maximum"),
        AdbCommand("settings put system trackball_wake_screen 1", "Enable trackball wake"),

        // === Touch Panel Properties ===
        AdbCommand("setprop persist.sys.touch.sample_rate 300", "Set touch sample rate to 300Hz"),
        AdbCommand("setprop persist.sys.touch.report_rate 300", "Set touch report rate to 300Hz"),
        AdbCommand("setprop persist.sys.touch.scan_period 2", "Set touch scan period to 2ms"),
        AdbCommand("setprop persist.sys.touch.smoothing 0", "Disable touch smoothing"),
        AdbCommand("setprop persist.sys.touch.resolution 1", "Enable high touch resolution"),
        AdbCommand("setprop persist.sys.touch.noise_filter 0", "Disable touch noise filter"),
        AdbCommand("setprop persist.sys.touch.multi_count 10", "Support 10 simultaneous touches"),
        AdbCommand("setprop persist.sys.touch.sensitivity high", "Set touch sensitivity to high"),
        AdbCommand("setprop persist.sys.touch.pressure_threshold 1", "Set pressure threshold to minimum"),
        AdbCommand("setprop persist.sys.touch.edge_filter 0", "Disable edge filter"),
        AdbCommand("setprop persist.sys.touch.grip_rejection 0", "Disable grip rejection"),
        AdbCommand("setprop persist.sys.touch.palm_filter 0", "Disable palm filter"),
        AdbCommand("setprop persist.sys.touch.jitter_filter 0", "Disable jitter filter"),
        AdbCommand("setprop persist.sys.touch.averaging_filter 0", "Disable averaging filter"),
        AdbCommand("setprop persist.sys.touch.interpolation 0", "Disable touch interpolation"),
        AdbCommand("setprop persist.sys.touch.down_timeout 0", "Set touch down timeout to 0ms"),

        // === Input Configuration Properties ===
        AdbCommand("setprop persist.sys.input.sensitivity 10", "Set input sensitivity to max"),
        AdbCommand("setprop persist.sys.input.pointer_speed 7", "Set input pointer speed to 7"),
        AdbCommand("setprop persist.sys.input.hover_distance 0", "Set hover distance to 0"),
        AdbCommand("setprop persist.sys.input.pressure_gain 2.0", "Double pressure gain"),
        AdbCommand("setprop persist.sys.input.size_bias 0", "Remove input size bias"),
        AdbCommand("setprop persist.sys.input.orientation_aware 0", "Disable orientation awareness"),
    )

    // ==========================================
    // VIBRATION REMOVAL - COMPLETE (ALL COMMANDS)
    // ==========================================
    val vibrationCommands = listOf(
        // === System Settings ===
        AdbCommand("settings put system haptic_feedback_enabled 0", "Disable haptic feedback"),
        AdbCommand("settings put system vibrate_when_ringing 0", "Disable vibrate when ringing"),
        AdbCommand("settings put system vibrate_on 0", "Disable vibrate globally"),
        AdbCommand("settings put system notification_vibration_intensity 0", "Disable notification vibration"),
        AdbCommand("settings put system haptic_feedback_intensity 0", "Disable haptic intensity"),
        AdbCommand("settings put system ring_vibration_intensity 0", "Disable ring vibration intensity"),
        AdbCommand("settings put system alarm_vibration_intensity 0", "Disable alarm vibration"),
        AdbCommand("settings put system media_vibration_intensity 0", "Disable media vibration"),
        AdbCommand("settings put system touch_vibration_enabled 0", "Disable touch vibration"),
        AdbCommand("settings put system navigation_bar_haptic 0", "Disable navigation bar haptic"),
        AdbCommand("settings put system dtmf_tone 0", "Disable DTMF tone vibration"),
        AdbCommand("settings put system dtmf_tone_type 0", "Set DTMF tone type to 0"),
        AdbCommand("settings put system sound_effects_enabled 0", "Disable sound effects"),
        AdbCommand("settings put system vibrate_input_devices 0", "Disable input device vibration"),
        AdbCommand("settings put system vibration_pattern 0", "Set vibration pattern to none"),
        AdbCommand("settings put system tactile_feedback_enabled 0", "Disable tactile feedback"),
        AdbCommand("settings put system haptic_on_tap 0", "Disable haptic on tap"),
        AdbCommand("settings put system vibrate_on_touch 0", "Disable vibrate on touch"),

        // === Secure Settings ===
        AdbCommand("settings put secure keyboard_vibration_enabled 0", "Disable keyboard vibration"),
        AdbCommand("settings put secure vibrate_on_keypress 0", "Disable vibrate on keypress"),
        AdbCommand("settings put secure accessibility_vibration_enabled 0", "Disable accessibility vibration"),

        // === Global Settings ===
        AdbCommand("settings put global charging_vibration_enabled 0", "Disable charging vibration"),
        AdbCommand("settings put global apply_ramping_ringer 0", "Disable ramping ringer vibration"),
        AdbCommand("settings put global vibrate_while_ringing 0", "Disable vibrate while ringing"),
        AdbCommand("settings put global zen_mode_config_etag vibration_off", "Zen mode vibration off"),

        // === System Commands ===
        AdbCommand("cmd vibrator_manager cancel", "Cancel all active vibrations"),
        AdbCommand("cmd vibrator cancel", "Cancel vibrator"),

        // === Motorola Vibration ===
        AdbCommand("settings put system moto_haptic_feedback 0", "Disable Motorola haptic feedback"),
        AdbCommand("settings put system moto_vibrate_on_touch 0", "Disable Motorola vibrate on touch"),
        AdbCommand("settings put system moto_vibration_intensity 0", "Set Moto vibration intensity to 0"),
        AdbCommand("settings put system moto_keyboard_vibration 0", "Disable Moto keyboard vibration"),

        // === Properties ===
        AdbCommand("setprop persist.sys.haptic.enabled 0", "Disable system haptic property"),
        AdbCommand("setprop persist.sys.vibrate 0", "Disable system vibrate property"),
        AdbCommand("setprop ro.haptics.effect.intensity 0", "Set haptic effect intensity to 0"),
    )

    // ==========================================
    // GPU OPTIMIZATION FOR GAMING (ALL COMMANDS)
    // ==========================================
    val gpuCommands = listOf(
        // === Force GPU Rendering ===
        AdbCommand("settings put global force_gpu_rendering 1", "Force GPU rendering for all apps"),
        AdbCommand("settings put global force_msaa 0", "Disable forced 4x MSAA (save GPU)"),
        AdbCommand("settings put global enable_gpu_debug_layers 0", "Disable GPU debug layers"),
        AdbCommand("settings put global gpu_debug_app \"\"", "Clear GPU debug app"),
        AdbCommand("settings put global angle_enabled_app \"\"", "Clear ANGLE enabled app"),

        // === HWUI Renderer Properties ===
        AdbCommand("setprop debug.hwui.renderer skiagl", "Use Skia GL renderer"),
        AdbCommand("setprop debug.hwui.overdraw false", "Disable GPU overdraw detection"),
        AdbCommand("setprop debug.hwui.profile false", "Disable GPU rendering profile"),
        AdbCommand("setprop debug.hwui.show_layers_updates false", "Disable layer update display"),
        AdbCommand("setprop debug.hwui.show_overdraw false", "Disable overdraw display"),
        AdbCommand("setprop debug.hwui.show_non_rect_clip hide", "Hide non-rect clip"),

        // === HWUI Cache Sizes ===
        AdbCommand("setprop debug.hwui.texture_cache_size 96", "Set GPU texture cache to 96MB"),
        AdbCommand("setprop debug.hwui.layer_cache_size 64", "Set GPU layer cache to 64MB"),
        AdbCommand("setprop debug.hwui.path_cache_size 32", "Set GPU path cache to 32MB"),
        AdbCommand("setprop debug.hwui.gradient_cache_size 4", "Set GPU gradient cache to 4MB"),
        AdbCommand("setprop debug.hwui.drop_shadow_cache_size 8", "Set GPU shadow cache to 8MB"),
        AdbCommand("setprop debug.hwui.shape_cache_size 4", "Set GPU shape cache to 4MB"),
        AdbCommand("setprop debug.hwui.text_small_cache_width 2048", "Set text small cache width 2048"),
        AdbCommand("setprop debug.hwui.text_small_cache_height 2048", "Set text small cache height 2048"),
        AdbCommand("setprop debug.hwui.text_large_cache_width 4096", "Set text large cache width 4096"),
        AdbCommand("setprop debug.hwui.text_large_cache_height 4096", "Set text large cache height 4096"),
        AdbCommand("setprop debug.hwui.r_buffer_cache_size 8", "Set render buffer cache to 8MB"),
        AdbCommand("setprop debug.hwui.fbo_cache_size 32", "Set FBO cache size to 32"),

        // === OpenGL/EGL Properties ===
        AdbCommand("setprop debug.egl.trace none", "Disable OpenGL ES trace"),
        AdbCommand("setprop debug.egl.force_msaa false", "Disable forced MSAA in EGL"),
        AdbCommand("setprop debug.composition.type gpu", "Force GPU composition"),
        AdbCommand("setprop persist.sys.composition.type gpu", "Persist GPU composition"),

        // === GPU Governor ===
        AdbCommand("setprop persist.sys.gpu.governor performance", "Set GPU governor to performance"),
        AdbCommand("setprop persist.sys.gpu.max_freq 1000000000", "Set GPU max frequency to max"),
        AdbCommand("setprop persist.sys.gpu.min_freq 500000000", "Set GPU min frequency high"),
        AdbCommand("setprop persist.sys.gpu.boost 1", "Enable GPU boost"),

        // === Vulkan ===
        AdbCommand("setprop debug.vulkan.layers \"\"", "Disable Vulkan debug layers"),
        AdbCommand("setprop debug.vulkan.enable_callback 0", "Disable Vulkan callback"),
        AdbCommand("settings put global game_driver_all_apps 1", "Enable game driver for all apps"),
        AdbCommand("settings put global updatable_driver_production_opt_in_apps \"\"", "Clear driver opt-in apps"),
    )

    // ==========================================
    // CPU OPTIMIZATION FOR GAMING (ALL COMMANDS)
    // ==========================================
    val cpuCommands = listOf(
        // === Process Management ===
        AdbCommand("settings put global background_process_limit 2", "Limit background processes to 2"),
        AdbCommand("settings put global activity_manager_constants max_cached_processes=32", "Set max cached processes"),
        AdbCommand("settings put global activity_manager_constants background_settle_time=0", "Remove background settle time"),
        AdbCommand("settings put global activity_manager_constants top_to_fgs_grace_duration=60000", "Extend foreground grace to 60s"),
        AdbCommand("settings put global activity_manager_constants CUR_MAX_EMPTY_PROCESSES=4", "Limit empty processes to 4"),
        AdbCommand("settings put global activity_manager_constants CUR_MAX_CACHED_PROCESSES=8", "Limit cached processes to 8"),
        AdbCommand("settings put global activity_manager_constants CUR_TRIM_EMPTY_PROCESSES=2", "Trim empty processes at 2"),
        AdbCommand("settings put global activity_manager_constants CUR_TRIM_CACHED_PROCESSES=4", "Trim cached processes at 4"),

        // === Power & Performance Mode ===
        AdbCommand("settings put global low_power 0", "Disable low power mode"),
        AdbCommand("settings put global low_power_sticky 0", "Disable sticky low power mode"),
        AdbCommand("settings put global sustained_performance_mode 1", "Enable sustained performance"),
        AdbCommand("settings put global app_standby_enabled 0", "Disable app standby"),
        AdbCommand("settings put global forced_app_standby_enabled 0", "Disable forced app standby"),
        AdbCommand("settings put global adaptive_battery_management_enabled 0", "Disable adaptive battery"),
        AdbCommand("settings put global app_restriction_enabled 0", "Disable app restrictions"),

        // === Doze & Idle ===
        AdbCommand("dumpsys deviceidle disable", "Disable Doze mode completely"),
        AdbCommand("dumpsys deviceidle whitelist +com.motogamebooster", "Whitelist app from Doze"),
        AdbCommand("settings put global device_idle_constants inactive_to=2147483647", "Set device idle to max"),
        AdbCommand("settings put global device_idle_constants light_idle_to=2147483647", "Set light idle to max"),

        // === CPU Governor & Scheduling ===
        AdbCommand("setprop persist.sys.cpu.governor performance", "Set CPU governor to performance"),
        AdbCommand("setprop persist.sys.perf.topAppRenderThreadBoost.enable true", "Enable top app render thread boost"),
        AdbCommand("setprop persist.sys.perf.level 9", "Set performance level to max (9)"),
        AdbCommand("setprop persist.sys.NV_FPSLIMIT 0", "Remove FPS limit"),
        AdbCommand("setprop persist.sys.NV_POWERMODE 1", "Set power mode to max performance"),
        AdbCommand("setprop persist.sys.NV_STEREOCTRL 0", "Disable stereo control overhead"),

        // === Thermal Control ===
        AdbCommand("setprop persist.sys.thermal.throttle 0", "Disable thermal throttling"),
        AdbCommand("setprop persist.sys.thermal.monitor 0", "Disable thermal monitoring"),
        AdbCommand("settings put global thermal_shutdown_warning 0", "Disable thermal warnings"),

        // === Dalvik/ART VM ===
        AdbCommand("setprop dalvik.vm.heapsize 512m", "Set Dalvik heap to 512MB"),
        AdbCommand("setprop dalvik.vm.heapgrowthlimit 256m", "Set heap growth limit to 256MB"),
        AdbCommand("setprop dalvik.vm.heapminfree 4m", "Set min free heap to 4MB"),
        AdbCommand("setprop dalvik.vm.heapmaxfree 16m", "Set max free heap to 16MB"),
        AdbCommand("setprop dalvik.vm.heaptargetutilization 0.75", "Set heap target utilization to 75%"),
        AdbCommand("setprop dalvik.vm.usejit true", "Enable JIT compilation"),
        AdbCommand("setprop dalvik.vm.jit.codecachesize 6", "Set JIT code cache to 6MB"),
        AdbCommand("setprop dalvik.vm.dex2oat-Xms 64m", "Set dex2oat min heap to 64MB"),
        AdbCommand("setprop dalvik.vm.dex2oat-Xmx 512m", "Set dex2oat max heap to 512MB"),
        AdbCommand("setprop dalvik.vm.dex2oat-threads 4", "Use 4 threads for dex2oat"),
        AdbCommand("setprop dalvik.vm.image-dex2oat-threads 4", "Use 4 threads for image dex2oat"),
        AdbCommand("setprop dalvik.vm.dex2oat-filter speed", "Set dex2oat filter to speed"),
        AdbCommand("setprop dalvik.vm.image-dex2oat-filter speed", "Set image dex2oat to speed"),

        // === Scheduler ===
        AdbCommand("setprop persist.sys.io.scheduler noop", "Set IO scheduler to noop"),
        AdbCommand("setprop persist.sys.sched_policy 1", "Set scheduler policy to performance"),
    )

    // ==========================================
    // MEMORY & SYSTEM OPTIMIZATION (ALL COMMANDS)
    // ==========================================
    val memoryCommands = listOf(
        // === Kill Background ===
        AdbCommand("am kill-all", "Kill all background apps"),
        AdbCommand("am send-trim-memory com.android.systemui RUNNING_CRITICAL", "Trim SystemUI memory"),
        AdbCommand("am send-trim-memory com.android.launcher3 RUNNING_CRITICAL", "Trim Launcher memory"),

        // === Sync & Background Services ===
        AdbCommand("settings put global auto_sync 0", "Disable auto-sync"),
        AdbCommand("settings put secure backup_enabled 0", "Disable backup service"),
        AdbCommand("settings put global data_roaming 0", "Disable data roaming"),
        AdbCommand("settings put global package_verifier_enable 0", "Disable package verifier"),
        AdbCommand("settings put global verifier_verify_adb_installs 0", "Disable ADB install verification"),

        // === Window Manager ===
        AdbCommand("settings put global freeform_window_management 0", "Disable freeform windows"),
        AdbCommand("settings put global enable_freeform_support 0", "Disable freeform support"),
        AdbCommand("settings put global enable_bubbles 0", "Disable bubbles"),
        AdbCommand("settings put global force_resizable_activities 0", "Disable force resizable activities"),

        // === UI Overhead Reduction ===
        AdbCommand("settings put global font_scale 1.0", "Reset font scale to 1.0"),
        AdbCommand("settings put system notification_pulse 0", "Disable notification LED pulse"),
        AdbCommand("settings put secure screensaver_enabled 0", "Disable screensaver"),
        AdbCommand("settings put secure doze_enabled 0", "Disable always-on display"),
        AdbCommand("settings put secure doze_always_on 0", "Disable doze always on"),
        AdbCommand("settings put secure doze_pulse_on_pick_up 0", "Disable pulse on pick up"),
        AdbCommand("settings put secure doze_pulse_on_double_tap 0", "Disable pulse on double tap"),
        AdbCommand("settings put secure doze_tap_gesture 0", "Disable doze tap gesture"),
        AdbCommand("settings put secure camera_double_tap_power_gesture_disabled 1", "Disable camera gesture"),
        AdbCommand("settings put secure camera_double_twist_to_flip_enabled 0", "Disable camera twist"),
        AdbCommand("settings put secure system_navigation_keys_enabled 0", "Disable navigation keys"),
        AdbCommand("settings put secure assistant 0", "Disable assistant shortcut"),
        AdbCommand("settings put secure show_notification_channel_warnings 0", "Disable notification warnings"),

        // === Storage Optimization ===
        AdbCommand("setprop persist.sys.dalvik.vm.lib.2 libart.so", "Use ART runtime"),
        AdbCommand("setprop persist.sys.use_dithering 0", "Disable dithering"),
        AdbCommand("setprop persist.sys.use_16bpp_alpha 1", "Use 16bpp alpha for memory savings"),

        // === Logging Reduction ===
        AdbCommand("setprop persist.sys.logging_enabled 0", "Disable system logging"),
        AdbCommand("settings put global dropbox_max_files 0", "Disable dropbox log collection"),
        AdbCommand("settings put global netstats_enabled 0", "Disable network statistics"),
        AdbCommand("settings put global cached_apps_freezer enabled", "Enable app freezer for cached apps"),
    )

    // ==========================================
    // NETWORK OPTIMIZATION FOR GAMING (ALL COMMANDS)
    // ==========================================
    val networkCommands = listOf(
        // === DNS Optimization ===
        AdbCommand("settings put global private_dns_mode hostname", "Enable private DNS"),
        AdbCommand("settings put global private_dns_specifier dns.google", "Set DNS to Google (8.8.8.8)"),

        // === WiFi Optimization ===
        AdbCommand("settings put global wifi_scan_throttle_enabled 0", "Disable WiFi scan throttle"),
        AdbCommand("settings put global wifi_supplicant_scan_interval 300000", "Reduce WiFi scan to every 5min"),
        AdbCommand("settings put global wifi_power_save 0", "Disable WiFi power save"),
        AdbCommand("settings put global wifi_suspend_optimizations_enabled 0", "Disable WiFi suspend optimizations"),
        AdbCommand("settings put global wifi_enhanced_auto_join 1", "Enable enhanced WiFi auto join"),
        AdbCommand("settings put global wifi_scan_always_enabled 0", "Disable always WiFi scanning"),
        AdbCommand("settings put global wifi_watchdog_poor_network_test_enabled 0", "Disable poor network test"),
        AdbCommand("settings put global wifi_idle_ms 3600000", "Set WiFi idle to 1 hour"),
        AdbCommand("settings put global wifi_frameworks_scan_interval 300000", "Set WiFi framework scan to 5min"),
        AdbCommand("settings put global wifi_max_dhcp_retry_count 3", "Limit DHCP retries to 3"),

        // === Mobile Data Optimization ===
        AdbCommand("settings put global tether_dun_required 0", "Disable DUN required for tether"),
        AdbCommand("settings put global mobile_data_always_on 1", "Keep mobile data always on"),
        AdbCommand("settings put global network_scoring_provisioned 1", "Enable network scoring"),

        // === TCP/Network Properties ===
        AdbCommand("setprop net.tcp.buffersize.default 4096,87380,110208,4096,16384,110208", "Optimize default TCP buffers"),
        AdbCommand("setprop net.tcp.buffersize.wifi 524288,1048576,2097152,262144,524288,1048576", "Optimize WiFi TCP buffers"),
        AdbCommand("setprop net.tcp.buffersize.lte 524288,1048576,2097152,262144,524288,1048576", "Optimize LTE TCP buffers"),
        AdbCommand("setprop net.tcp.buffersize.umts 4094,87380,1220608,4096,16384,1220608", "Optimize UMTS TCP buffers"),
        AdbCommand("setprop net.tcp.buffersize.hspa 4094,87380,1220608,4096,16384,1220608", "Optimize HSPA TCP buffers"),
        AdbCommand("setprop net.tcp.buffersize.5g 524288,2097152,4194304,262144,1048576,2097152", "Optimize 5G TCP buffers"),
        AdbCommand("setprop net.tcp.default_init_rwnd 60", "Set initial receive window to 60"),
        AdbCommand("setprop net.dns.search \"\"", "Clear DNS search domain"),
        AdbCommand("setprop net.gprs.local-ip \"\"", "Clear GPRS local IP"),
        AdbCommand("setprop persist.sys.net.tcp_congestion cubic", "Set TCP congestion control to cubic"),

        // === Data Saver ===
        AdbCommand("cmd netpolicy set restrict-background false", "Disable data saver"),
        AdbCommand("settings put global network_recommendations_enabled 0", "Disable network recommendations"),
        AdbCommand("settings put global captive_portal_detection_enabled 0", "Disable captive portal detection"),

        // === Bluetooth Optimization (for BT controllers) ===
        AdbCommand("settings put global bluetooth_a2dp_sink_priority 0", "Set BT audio priority low"),
        AdbCommand("settings put global bluetooth_disabled_profiles 1", "Disable unnecessary BT profiles"),
    )

    // ==========================================
    // MOTOROLA-SPECIFIC OPTIMIZATIONS (ALL COMMANDS)
    // ==========================================
    val motorolaCommands = listOf(
        // === Moto Display ===
        AdbCommand("settings put system moto_display_enabled 0", "Disable Moto Display"),
        AdbCommand("settings put system attentive_display 0", "Disable attentive display"),
        AdbCommand("settings put secure doze_enabled 0", "Disable Moto Doze display"),
        AdbCommand("settings put system moto_peek_display 0", "Disable Moto Peek display"),
        AdbCommand("settings put system moto_ambient_display 0", "Disable Moto Ambient display"),

        // === Moto Actions & Gestures ===
        AdbCommand("settings put system moto_actions_enabled 0", "Disable Moto Actions"),
        AdbCommand("settings put system moto_gesture_enabled 0", "Disable Moto Gestures"),
        AdbCommand("settings put system moto_one_button_nav 0", "Disable Moto one button nav"),
        AdbCommand("settings put system moto_chop_chop 0", "Disable chop-chop flashlight"),
        AdbCommand("settings put system moto_twist_twist 0", "Disable twist-twist camera"),
        AdbCommand("settings put system moto_flip_to_dnd 0", "Disable flip to DND"),
        AdbCommand("settings put system moto_lift_to_unlock 0", "Disable lift to unlock"),
        AdbCommand("settings put system moto_swipe_shrink 0", "Disable swipe to shrink"),

        // === Moto Performance ===
        AdbCommand("settings put global moto_performance_mode 1", "Enable Moto performance mode"),
        AdbCommand("settings put system gametime_dnd_mode 1", "Enable Gametime DND mode"),
        AdbCommand("settings put system moto_game_mode 1", "Enable Moto Game Mode"),
        AdbCommand("settings put system moto_battery_optimization gaming", "Set battery optimization to gaming"),

        // === Moto Touch ===
        AdbCommand("settings put system edge_touch_rejection 0", "Disable edge touch rejection"),
        AdbCommand("settings put system moto_edge_sensitivity 1", "Enable Moto edge sensitivity"),
        AdbCommand("settings put system moto_touch_response fast", "Set Moto touch response to fast"),

        // === Moto Camera & Sensors (Reduce overhead) ===
        AdbCommand("settings put system moto_camera_gesture 0", "Disable camera gesture"),
        AdbCommand("settings put system moto_sensor_wakeup 0", "Disable sensor wakeup"),
        AdbCommand("settings put system moto_proximity_wakeup 0", "Disable proximity wakeup"),
        AdbCommand("settings put system moto_approach_wakeup 0", "Disable approach wakeup"),

        // === Moto Background Services ===
        AdbCommand("settings put system moto_discovery_enabled 0", "Disable Moto Discovery"),
        AdbCommand("settings put global moto_bug_report 0", "Disable Moto bug reports"),
        AdbCommand("settings put system moto_assist_enabled 0", "Disable Moto Assist"),
    )

    fun getAllCommands(): List<AdbCommand> {
        return touchLatencyCommands +
                fluidityCommands +
                sensitivityCommands +
                vibrationCommands +
                gpuCommands +
                cpuCommands +
                memoryCommands +
                networkCommands +
                motorolaCommands
    }

    fun getCommandsByCategory(): Map<String, List<AdbCommand>> {
        return mapOf(
            "Touch Latency Reduction" to touchLatencyCommands,
            "Fluidity & Animations" to fluidityCommands,
            "Touch & Mouse Sensitivity" to sensitivityCommands,
            "Vibration Removal" to vibrationCommands,
            "GPU Optimization" to gpuCommands,
            "CPU Optimization" to cpuCommands,
            "Memory Optimization" to memoryCommands,
            "Network Optimization" to networkCommands,
            "Motorola-Specific" to motorolaCommands,
        )
    }

    fun getTotalCommandCount(): Int = getAllCommands().size
}

data class AdbCommand(
    val command: String,
    val description: String,
    val requiresReboot: Boolean = false
)
