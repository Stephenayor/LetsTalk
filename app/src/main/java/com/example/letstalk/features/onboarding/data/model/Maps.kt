package com.example.letstalk.features.onboarding.data.model

import com.google.gson.annotations.SerializedName


data class Maps (
  @SerializedName("googleMaps"     ) var googleMaps     : String? = null,
  @SerializedName("openStreetMaps" ) var openStreetMaps : String? = null
)