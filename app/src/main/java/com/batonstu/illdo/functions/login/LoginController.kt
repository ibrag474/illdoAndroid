package com.batonstu.illdo.functions.login

import android.annotation.SuppressLint
import android.content.Intent
import android.util.Log
import android.view.View
import com.batonstu.illdo.MainActivity
import com.batonstu.illdo.R
import com.batonstu.illdo.api.LoginService
import com.batonstu.illdo.api.model.LoginRequest
import com.batonstu.illdo.functions.base.BaseController
import com.batonstu.illdo.functions.login.LoginState.Command.ShowError
import com.batonstu.illdo.functions.login.LoginState.Command.StoreToken
import com.batonstu.illdo.functions.login.LoginState.Command.SubmitCredentials
import com.batonstu.illdo.functions.login.LoginState.Event.ReceivedError
import com.batonstu.illdo.functions.login.LoginState.Event.ReceivedSuccess
import com.batonstu.illdo.functions.login.LoginState.Event.TypedEmail
import com.batonstu.illdo.functions.login.LoginState.Event.TypedPassword
import com.batonstu.illdo.utils.PreferenceUtils
import com.batonstu.illdo.utils.extensions.onTextChanged
import com.batonstu.illdo.utils.subscribeWithRx
import com.trafi.state.StateMachine
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import kotlinx.android.synthetic.main.controller_login.*
import javax.inject.Inject

class LoginController : BaseController() {
    override var layoutId = R.layout.controller_login

    @Inject
    lateinit var loginService: LoginService

    private val machine by lazy { StateMachine(LoginState()) }

    override fun onViewCreated(view: View) {
        loginEmailInput.onTextChanged { text -> machine.transition(TypedEmail(text.toString())) }
        loginPasswordInput.onTextChanged { text -> machine.transition(TypedPassword(text.toString())) }
        loginSubmitButton.setOnClickListener {
            machine.transition(LoginState.Event.TappedLogin)
        }
    }

    override fun postViewCreated(view: View) {
        machine.subscribeWithRx(this) { boundState, newState ->
            loginSubmitButton.isEnabled = newState.canGoNext
            if (boundState != null) {
                when (newState.command) {
                    is SubmitCredentials -> {
                        postLogin(newState.command.credentials)
                    }
                    is StoreToken -> {
                        PreferenceUtils.setToken(context, newState.command.token)
                        startActivity(Intent(applicationContext, MainActivity::class.java))
                    }
                    is ShowError -> {
                        Log.d("LoginController", newState.command.error)
                    }
                }
            }
        }
    }

    @SuppressLint("CheckResult")
    private fun postLogin(loginRequest: LoginRequest) {
        loginService
            .postLogin(loginRequest)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { success ->
                    machine.transition(ReceivedSuccess(success))
                },
                { error ->
                    machine.transition(ReceivedError(error.toString()))
                }
            )
    }
}
