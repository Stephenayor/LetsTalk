package com.example.letstalk.features.onboarding.data

import com.example.letstalk.features.onboarding.data.model.Countries
import retrofit2.http.GET

interface AuthWebService {
    @GET("")
    suspend fun getCountries(): Countries
}