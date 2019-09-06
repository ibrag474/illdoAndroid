package com.batonstu.illdo.api

import com.batonstu.illdo.api.model.JobsResponse
import com.batonstu.illdo.api.model.JobsSearchResponse
import io.reactivex.Observable
import retrofit2.http.GET
import retrofit2.http.Query

interface AppService {
    @GET("api/jobs")
    fun getJobs(): Observable<JobsResponse>

    @GET("jobs/search")
    fun searchJobs(
        @Query("tags", encoded = true) tags: List<String>,
        @Query("city", encoded = true) city: String? = null,
        @Query("country", encoded = true) country: String? = null
    ): Observable<JobsSearchResponse>
}
