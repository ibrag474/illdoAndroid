package com.batonstu.illdo.functions.jobs

import com.batonstu.illdo.api.model.JobsModel
import com.batonstu.illdo.api.model.JobsSearchResponse
import com.batonstu.illdo.functions.jobs.JobsState.Event
import com.trafi.state.State

data class JobsState(
    val command: Command? = null,
    val jobsSearchResult: List<JobsModel> = emptyList()
) : State<JobsState, Event> {

    sealed class Event {
        data class ReceivedFilteredJobs(val response: JobsSearchResponse) : Event()
        data class ReceivedError(val error: String) : Event()
        object TappedSearchJobs : Event()
    }

    sealed class Command {
        object SearchJobs : Command()
    }

    override fun reduce(event: Event): JobsState = when (event) {
        is Event.ReceivedFilteredJobs -> copy(jobsSearchResult = event.response.jobs)
        is Event.ReceivedError -> copy()
        is Event.TappedSearchJobs -> copy(command = Command.SearchJobs)
    }

    override fun clearCommand() = this.copy(command = null)
}
