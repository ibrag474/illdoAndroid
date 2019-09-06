package com.batonstu.illdo.api.model

data class JobsResponse(
    val jobs: List<JobsModel>
) : BaseResponse()
