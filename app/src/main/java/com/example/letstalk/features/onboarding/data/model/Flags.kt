package com.example.letstalk.features.onboarding.data.model

import com.google.gson.annotations.SerializedName


data class Flags (
  @SerializedName("svg" ) var svg : String? = null,
  @SerializedName("png" ) var png : String? = null
)