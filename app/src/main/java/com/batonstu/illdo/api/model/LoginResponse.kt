package com.batonstu.illdo.api.model

data class LoginResponse(
    val success: LoginModel
) : BaseResponse()

data class LoginModel(
    val message: String,
    val token: String
)
