package com.batonstu.illdo.api

import com.batonstu.illdo.api.model.LoginRequest
import com.batonstu.illdo.api.model.LoginResponse
import io.reactivex.Observable
import retrofit2.http.Body
import retrofit2.http.POST

interface LoginService {

    @POST("auth/login")
    fun postLogin(@Body loginRequest: LoginRequest): Observable<LoginResponse>
}
