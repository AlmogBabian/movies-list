package com.example.movies_list.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "Profile")
data class Profile(
@PrimaryKey(autoGenerate = true)
val id: Int = 1,
val bio: String?,
val userName:String,
val photo: String?,
val genre: String?


)

{}