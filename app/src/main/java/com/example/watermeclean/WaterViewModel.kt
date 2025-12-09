package com.example.watermeclean

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.watermeclean.data.Plant
import com.example.watermeclean.data.PlantData
import com.example.watermeclean.data.WorkManagerWaterRepository

class WaterViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = WorkManagerWaterRepository(application)

    val plants: List<Plant> = PlantData.plants

    fun scheduleReminder(plant: Plant) {
        val name = getApplication<Application>().getString(plant.nameRes)
        repository.scheduleReminder(
            plantName = name,
            delaySeconds = plant.reminderDelaySeconds
        )
    }
}
