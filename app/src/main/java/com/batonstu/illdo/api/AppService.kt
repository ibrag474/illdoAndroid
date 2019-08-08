package com.batonstu.illdo.api

import com.batonstu.illdo.api.model.*
import io.reactivex.Observable
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AppService {
    @GET("api/jobs")
    fun getJobs(): Observable<JobsResponse>

    @POST("auth/login")
    fun postLogin(@Body loginRequest: LoginRequest): Observable<LoginResponse>
}