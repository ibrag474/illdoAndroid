package com.batonstu.illdo.utils

import com.bluelinelabs.conductor.rxlifecycle2.ControllerEvent
import com.bluelinelabs.conductor.rxlifecycle2.RxController
import com.trafi.state.OnStateUpdate
import com.trafi.state.State
import com.trafi.state.StateListener
import com.trafi.state.StateMachine
import io.reactivex.Observable

fun <T : State<T, E>, E> StateMachine<T, E>.subscribeWithRx(
    rxController: RxController,
    onUpdate: OnStateUpdate<T>
) {
    val listener = object : StateListener<T, E> {
        override fun onStateUpdated(oldState: T, newState: T) = onUpdate(oldState, newState)
    }

    Observable
        .create<Unit> { }
        .compose(rxController.bindUntilEvent(ControllerEvent.DESTROY_VIEW))
        .doOnSubscribe { addListener(listener) }
        .doOnTerminate { removeListener(listener) }
        .subscribe()

    onUpdate(null, state)
}
