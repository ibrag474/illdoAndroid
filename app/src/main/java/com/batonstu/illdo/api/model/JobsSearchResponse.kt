package com.batonstu.illdo.api.model

import com.squareup.moshi.Json

data class JobsSearchResponse(
    val jobs: List<JobsModel>
) : BaseResponse()

data class JobsModel(
    val wage: Wage,
    val location: Location,
    val tags: List<String>,
    @field:Json(name = "_id") val id: String,
    val title: String,
    val description: String
)

data class Wage(
    val amountInCents: Double,
    val currency: String
) {
    val amount: Double
        get() = amountInCents / 100.0
}

data class Location(
    val city: String,
    val country: String
)