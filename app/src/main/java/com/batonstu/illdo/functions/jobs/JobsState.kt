package com.batonstu.illdo.functions.jobs

import com.batonstu.illdo.api.model.JobsModel
import com.batonstu.illdo.api.model.JobsSearchResponse
import com.batonstu.illdo.functions.jobs.JobsState.Event
import com.trafi.state.State

data class JobsState(
    val command: Command? = null,
    val tags: List<String> = emptyList(),
    val jobsSearchResult: List<JobsModel> = emptyList()
) : State<JobsState, Event> {

    sealed class Event {
        data class ReceivedFilteredJobs(val response: JobsSearchResponse) : Event()
        data class ReceivedError(val error: String) : Event()
        data class TypedTags(val tags: String) : Event()
    }

    sealed class Command {
        data class SearchJobs(val tags: List<String>) : Command()
    }

    override fun reduce(event: Event): JobsState = when (event) {
        is Event.ReceivedFilteredJobs -> copy(jobsSearchResult = event.response.jobs)
        is Event.ReceivedError -> copy()
        is Event.TypedTags -> copy(tags = putTagsToList(event.tags), command = Command.SearchJobs(putTagsToList(event.tags)))
    }

    private fun putTagsToList(tagsString: String): List<String> {
        return tagsString.split(" ")
    }

    override fun clearCommand() = this.copy(command = null)
}
