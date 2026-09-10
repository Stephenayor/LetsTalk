package com.example.letstalk.features.onboarding.data.model

import com.google.gson.annotations.SerializedName


data class Currencies (
  @SerializedName("code"   ) var code   : String? = null,
  @SerializedName("name"   ) var name   : String? = null,
  @SerializedName("symbol" ) var symbol : String? = null

)