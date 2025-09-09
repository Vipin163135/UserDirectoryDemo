package com.demo.userdirectoryapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "users")
data class UserData(

    @PrimaryKey var email      : String     ,
    var gender     : String?     = null,
    var name       : Name?       = Name(),
    var location   : Location?   = Location(),
    var dob        : Dob?        = Dob(),
    var phone      : String?     = null,
    var cell       : String?     = null,
    var picture    : Picture?    = Picture(),
    var nat        : String?     = null

)

data class Name(
    var title : String? = null,
    var first : String? = null,
    var last  : String? = null
)

data class Location (

    var street      : Street?      = Street(),
    var city        : String?      = null,
    var state       : String?      = null,
    var country     : String?      = null,
    var postcode    : String?      = null,
//    var timezone    : Timezone?    = Timezone()

)

data class Street (
    var number : Int?    = null,
    var name   : String? = null
)

data class Dob (
    var date : String? = null,
    var age  : Int?    = null
)


data class Picture (

    var large     : String? = null,
    var medium    : String? = null,
    var thumbnail : String? = null

)