package com.batonstu.illdo.functions.jobs.model

data class JobsSearchRequest(
    val tags: List<String>,
    val city: String? = null,
    val country: String? = null
)