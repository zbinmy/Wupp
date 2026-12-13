package com.wa.beastclient.core.service

import android.content.Context

/**
 * Local opt-in registry for presence-history monitoring.
 *
 * Monitoring is disabled by default. Values are stored in the app's private
 * SharedPreferences and are never uploaded or synced.
 */
object PresenceMonitoringStore {
    private const val PREFS = "zwa_presence_monitoring"
    private const val KEY_ENABLED_JIDS = "enabled_jids"

    fun isEnabled(context: Context, jid: String): Boolean {
        val cleanJid = jid.trim()
        if (cleanJid.isBlank()) return false
        return context.applicationContext
            .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getStringSet(KEY_ENABLED_JIDS, emptySet())
            ?.contains(cleanJid) == true
    }

    fun setEnabled(context: Context, jid: String, enabled: Boolean) {
        val cleanJid = jid.trim()
        require(cleanJid.isNotBlank()) { "jid must not be blank" }
        val prefs = context.applicationContext
            .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val current = prefs.getStringSet(KEY_ENABLED_JIDS, emptySet())
            ?.toMutableSet() ?: mutableSetOf()
        if (enabled) current.add(cleanJid) else current.remove(cleanJid)
        prefs.edit().putStringSet(KEY_ENABLED_JIDS, current).apply()
    }

    fun enabledJids(context: Context): Set<String> =
        context.applicationContext
            .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getStringSet(KEY_ENABLED_JIDS, emptySet())
            ?.toSet() ?: emptySet()
}
