package com.batonstu.illdo.utils

import android.content.Context
import android.preference.PreferenceManager

object PreferenceUtils {

    private const val TOKEN = "token"

    fun getToken(context: Context): String? {
        return PreferenceManager
            .getDefaultSharedPreferences(context)
            .getString(TOKEN, null)
    }

    fun setToken(context: Context, token: String) {
        val pref = PreferenceManager.getDefaultSharedPreferences(context)
        pref.edit().putString(TOKEN, token).apply()
    }

    fun deleteToken(context: Context) {
        val pref = PreferenceManager.getDefaultSharedPreferences(context)
        pref.edit().remove(TOKEN).apply()
    }
}
