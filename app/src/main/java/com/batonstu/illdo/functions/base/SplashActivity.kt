package com.batonstu.illdo.functions.base

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.batonstu.illdo.LoginActivity
import com.batonstu.illdo.MainActivity
import com.batonstu.illdo.utils.PreferenceUtils

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (PreferenceUtils.getToken(this).isNullOrBlank()) {
            startActivity(Intent(applicationContext, LoginActivity::class.java))
        } else {
            startActivity(Intent(applicationContext, MainActivity::class.java))
        }
    }
}
