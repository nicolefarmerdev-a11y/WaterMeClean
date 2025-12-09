package com.example.watermeclean.data


import com.example.watermeclean.R

object PlantData {
    val plants = listOf(
        Plant(
            id = 1,
            nameRes = R.string.plant_name_monstera,
            wateringIntervalRes = R.string.water_interval_daily,
            reminderDelaySeconds = 10L
        ),
        Plant(
            id = 2,
            nameRes = R.string.plant_name_ficus,
            wateringIntervalRes = R.string.water_interval_every_3_days,
            reminderDelaySeconds = 15L
        ),
        Plant(
            id = 3,
            nameRes = R.string.plant_name_cactus,
            wateringIntervalRes = R.string.water_interval_weekly,
            reminderDelaySeconds = 20L
        )
    )
}
