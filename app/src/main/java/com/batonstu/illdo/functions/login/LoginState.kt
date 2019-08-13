package com.batonstu.illdo.functions.login

import com.batonstu.illdo.api.model.LoginRequest
import com.batonstu.illdo.functions.login.LoginState.Event
import com.batonstu.illdo.functions.login.LoginState.Command.*
import com.trafi.state.State

data class LoginState(
    val command: Command? = null,
    val email: String? = null,
    val password: String? = null
) : State<LoginState, Event> {

    val canGoNext: Boolean
        get() {
            return email.isNullOrBlank() && email.isNullOrBlank()
        }

    sealed class Event {
        object TappedLogin : Event()
        data class TypedEmail(val email: String): Event()
        data class TypedPassword(val password: String): Event()
    }

    sealed class Command {
        data class SubmitCredentials(val credentials: LoginRequest) : Command()
    }

    override fun reduce(event: Event): LoginState = when (event) {
        is Event.TappedLogin -> copy(command = SubmitCredentials(LoginRequest(email, password)))
        is Event.TypedEmail -> copy(email = event.email)
        is Event.TypedPassword -> copy(password = event.password)
    }

    override fun clearCommand() = this.copy(command = null)
}
