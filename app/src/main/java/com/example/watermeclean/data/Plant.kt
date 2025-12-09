package com.example.watermeclean.data

import androidx.annotation.StringRes

data class Plant(
    val id: Int,
    @StringRes val nameRes: Int,
    @StringRes val wateringIntervalRes: Int,
    val reminderDelaySeconds: Long
)
