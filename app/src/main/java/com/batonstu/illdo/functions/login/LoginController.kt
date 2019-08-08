package com.batonstu.illdo.functions.login

import android.annotation.SuppressLint
import android.util.Log
import android.view.View
import com.batonstu.illdo.R
import com.batonstu.illdo.api.AppService
import com.batonstu.illdo.api.model.LoginRequest
import com.batonstu.illdo.functions.base.BaseController
import kotlinx.android.synthetic.main.controller_login.*
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import javax.inject.Inject

class LoginController : BaseController() {
    override var layoutId = R.layout.controller_login

    @Inject
    lateinit var appService: AppService

    override fun onViewCreated(view: View) {
        loginSubmitButton.setOnClickListener {
            sendLoginRequest()
        }
    }

    private fun sendLoginRequest() {
        val email = loginEmailInput.text
        val password = loginPasswordInput.text
        postLogin(email.toString(), password.toString())
    }

    @SuppressLint("CheckResult")
    private fun postLogin(email: String, password: String) {
        appService
            .postLogin(LoginRequest(email, password))
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { success ->
                    Log.d("LoginController", success.success.token)
                },
                { error ->
                    Log.d("LoginController", error.toString())
                }
            )
    }
}
