package com.lab5.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.lab5.data.dao.SubjectDao
import com.lab5.data.dao.SubjectLabsDao
import com.lab5.data.entity.SubjectEntity
import com.lab5.data.entity.SubjectLabEntity

@Database(entities = [SubjectEntity::class, SubjectLabEntity::class], version = 1)
abstract class Lab5Database : RoomDatabase() {
    abstract val subjectsDao: SubjectDao
    abstract val subjectLabsDao: SubjectLabsDao
}