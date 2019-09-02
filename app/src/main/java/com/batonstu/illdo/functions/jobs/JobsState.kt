package com.batonstu.illdo.functions.jobs

import com.batonstu.illdo.api.model.JobsResponse
import com.batonstu.illdo.functions.jobs.JobsState.Event
import com.trafi.state.State

data class JobsState(
    val command: Command? = null,
    val jobsList: List<JobsResponse>
) : State<JobsState, Event> {
    sealed class Event {
        object ViewCreated : Event()
    }

    sealed class Command {
        object LoadJobs : Command()
    }

    override fun reduce(event: Event): JobsState {
        TODO("not implemented") // To change body of created functions use File | Settings | File Templates.
    }

    override fun clearCommand(): JobsState = copy(command = null)
}
