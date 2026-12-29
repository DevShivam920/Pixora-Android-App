package com.example.pixora

import android.app.Application
import com.cloudinary.android.MediaManager

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()

        val config = HashMap<String, String>()
        config["cloud_name"] = "djn58m1pi"  // replace with your Cloud name
        config["api_key"] = "692179744797713"        // replace with your API Key
        config["api_secret"] = "HiEyK-awzyRwOiuV-1Wt84AZ0wM"  // replace with your API Secret

        MediaManager.init(this, config)
    }
}