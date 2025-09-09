package com.demo.userdirectoryapp.database

import androidx.room.TypeConverter
import com.demo.userdirectoryapp.data.model.Dob
import com.demo.userdirectoryapp.data.model.Location
import com.demo.userdirectoryapp.data.model.Name
import com.demo.userdirectoryapp.data.model.Picture
import com.demo.userdirectoryapp.data.model.Street
import com.google.gson.Gson

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromName(name: Name?): String? {
        return gson.toJson(name)
    }

    @TypeConverter
    fun toName(json: String?): Name? {
        return json?.let { gson.fromJson(it, Name::class.java) }
    }

    @TypeConverter
    fun fromLocation(location: Location?): String? {
        return gson.toJson(location)
    }

    @TypeConverter
    fun toLocation(json: String?): Location? {
        return json?.let { gson.fromJson(it, Location::class.java) }
    }

    @TypeConverter
    fun fromPictures(picture: Picture?): String? {
        return gson.toJson(picture)
    }

    @TypeConverter
    fun toPictures(json: String?): Picture? {
        return json?.let { gson.fromJson(it, Picture::class.java) }
    }

    @TypeConverter
    fun fromDOB(dob: Dob?): String? {
        return gson.toJson(dob)
    }

    @TypeConverter
    fun toDOB(json: String?): Dob? {
        return json?.let { gson.fromJson(it, Dob::class.java) }
    }

    @TypeConverter
    fun fromStreet(street: Street?): String? {
        return gson.toJson(street)
    }

    @TypeConverter
    fun toStreet(json: String?): Street? {
        return json?.let { gson.fromJson(it, Street::class.java) }
    }

    // Repeat for Picture, Dob, etc.
}