package com.batonstu.illdo.functions.login

import com.batonstu.illdo.api.model.LoginRequest
import com.batonstu.illdo.api.model.LoginResponse
import com.batonstu.illdo.functions.login.LoginState.Event
import com.trafi.state.State

data class LoginState(
    val command: Command? = null,
    val email: String = "",
    val password: String = ""
) : State<LoginState, Event> {

    val canGoNext: Boolean
        get() {
            return email.isNotBlank() && password.isNotBlank()
        }

    sealed class Event {
        object TappedLogin : Event()
        data class TypedEmail(val email: String) : Event()
        data class TypedPassword(val password: String) : Event()
        data class ReceivedSuccess(val response: LoginResponse) : Event()
        data class ReceivedError(val error: String) : Event()
    }

    sealed class Command {
        data class SubmitCredentials(val credentials: LoginRequest) : Command()
        data class StoreToken(val token: String) : Command()
        data class ShowError(val error: String) : Command()
    }

    override fun reduce(event: Event): LoginState = when (event) {
        is Event.TappedLogin ->
            if (canGoNext) copy(command = Command.SubmitCredentials(LoginRequest(email, password)))
            else copy()
        is Event.TypedEmail -> copy(email = event.email)
        is Event.TypedPassword -> copy(password = event.password)
        is Event.ReceivedSuccess -> copy(command = Command.StoreToken(event.response.success.token))
        is Event.ReceivedError -> copy(command = Command.ShowError(event.error))
    }

    override fun clearCommand() = this.copy(command = null)
}
