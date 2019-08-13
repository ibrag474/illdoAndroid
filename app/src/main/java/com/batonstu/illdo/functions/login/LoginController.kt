package com.batonstu.illdo.functions.login

import android.annotation.SuppressLint
import android.util.Log
import android.view.View
import com.batonstu.illdo.R
import com.batonstu.illdo.api.AppService
import com.batonstu.illdo.api.model.LoginRequest
import com.batonstu.illdo.functions.base.BaseController
import com.batonstu.illdo.utils.subscribeWithRx
import com.trafi.state.StateMachine
import kotlinx.android.synthetic.main.controller_login.*
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import com.batonstu.illdo.functions.login.LoginState.Event.*
import com.batonstu.illdo.functions.login.LoginState.Command.*
import com.batonstu.illdo.utils.extensions.onTextChanged
import javax.inject.Inject

class LoginController : BaseController() {
    override var layoutId = R.layout.controller_login

    @Inject
    lateinit var appService: AppService

    private val machine by lazy { StateMachine(LoginState()) }

    override fun onViewCreated(view: View) {
        loginEmailInput.onTextChanged { text -> machine.transition(TypedEmail(text.toString())) }
        loginPasswordInput.onTextChanged { text -> machine.transition(TypedPassword(text.toString())) }
        loginSubmitButton.setOnClickListener {
            machine.transition(TappedLogin)
        }
    }

    override fun postViewCreated(view: View) {
        machine.subscribeWithRx(this) {boundState, newState ->
            if (boundState != null) {
                when (newState.command) {
                    is SubmitCredentials -> {
                        postLogin(newState.command.credentials)
                    }
                }
            }
        }
    }

    @SuppressLint("CheckResult")
    private fun postLogin(loginRequest: LoginRequest) {
        appService
            .postLogin(loginRequest)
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
