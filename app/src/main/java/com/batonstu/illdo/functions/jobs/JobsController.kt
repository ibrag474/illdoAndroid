package com.batonstu.illdo.functions.jobs

import android.annotation.SuppressLint
import android.util.Log
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.batonstu.illdo.R
import com.batonstu.illdo.api.AppService
import com.batonstu.illdo.api.model.JobsModel
import com.batonstu.illdo.functions.base.BaseController
import com.batonstu.illdo.functions.jobs.model.JobsSearchRequest
import com.batonstu.illdo.utils.adapter.DelegateAdapter
import com.trafi.state.StateMachine
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import kotlinx.android.synthetic.main.controller_jobs.*
import javax.inject.Inject
import com.batonstu.illdo.functions.jobs.JobsState.Event.*
import com.batonstu.illdo.functions.jobs.JobsState.Command.*
import com.batonstu.illdo.utils.adapter.DisplayableItem
import com.batonstu.illdo.utils.subscribeWithRx

class JobsController : BaseController() {
    override var layoutId: Int = R.layout.controller_jobs

    @Inject
    lateinit var appService: AppService

    private val machine by lazy { StateMachine(JobsState()) }

    private val adapter = DelegateAdapter()

    override fun onViewCreated(view: View) {
        jobsList.adapter = adapter
        jobsList.layoutManager = LinearLayoutManager(applicationContext)
    }

    override fun postViewCreated(view: View) {
        machine.subscribeWithRx(this) { boundState, newState ->
            if (boundState?.jobsSearchResult != newState.jobsSearchResult) {
                adapter.updateItems(listToDisplayableItem(newState.jobsSearchResult))
            }
            when (newState.command) {
                is SearchJobs -> searchJobs(JobsSearchRequest(tags = listOf("expensiveCar", "robbery", "illegal")))
            }
        }
        machine.transition(TappedSearchJobs)
    }

    private fun listToDisplayableItem(array: List<JobsModel>): List<DisplayableItem> {
        return array
            .map { item ->
                JobsDisplayableItem(item, ::onJobClicked)
            }
    }

    private fun onJobClicked(id: String) {
        Log.d("JobsController", "JobClicked $id")
    }

    @SuppressLint("CheckResult")
    private fun searchJobs(filters: JobsSearchRequest) {
        appService
            .searchJobs(filters.tags, filters.city, filters.country)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { success ->
                    machine.transition(ReceivedFilteredJobs(success))
                }, { error ->
                    machine.transition(ReceivedError(error.toString()))
                })
    }
}
