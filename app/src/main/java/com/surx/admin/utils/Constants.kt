package com.surx.admin.utils

object Constants {
    // Firebase paths
    const val FIREBASE_CLIENTS = "clients"
    const val FIREBASE_COMMANDS = "commands"
    const val FIREBASE_TELEMETRY = "telemetry"
    const val FIREBASE_LOGS = "logs"

    // Preference keys
    const val PREF_NAME = "surx_admin_pref"
    const val PREF_IS_LOGGED_IN = "is_logged_in"
    const val PREF_ADMIN_UID = "admin_uid"
    const val PREF_ADMIN_EMAIL = "admin_email"

    // Database
    const val DATABASE_NAME = "surx_admin_db"

    // Command status
    const val STATUS_SENT = "SENT"
    const val STATUS_DELIVERED = "DELIVERED"
    const val STATUS_EXECUTED = "EXECUTED"
    const val STATUS_FAILED = "FAILED"

    // Timeouts
    const val COMMAND_TIMEOUT = 30000L // 30 seconds
    const val TELEMETRY_UPDATE_INTERVAL = 5000L // 5 seconds
}