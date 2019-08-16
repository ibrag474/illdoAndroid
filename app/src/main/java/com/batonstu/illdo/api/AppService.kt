package com.batonstu.illdo.api

import com.batonstu.illdo.api.model.JobsResponse
import io.reactivex.Observable
import retrofit2.http.GET

interface AppService {
    @GET("api/jobs")
    fun getJobs(): Observable<JobsResponse>
}
