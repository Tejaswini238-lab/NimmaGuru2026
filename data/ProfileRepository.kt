package com.example.nimmaguru.data

import com.example.nimmaguru.model.Profile

object ProfileRepository {

    private var profile = Profile()

    fun saveProfile(newProfile: Profile) {

        profile = newProfile
    }

    fun getProfile(): Profile {

        return profile
    }
}