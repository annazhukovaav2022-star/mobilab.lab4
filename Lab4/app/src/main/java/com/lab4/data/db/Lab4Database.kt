package com.lab4.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.lab4.data.dao.SubjectDao
import com.lab4.data.dao.SubjectLabsDao
import com.lab4.data.entity.SubjectEntity
import com.lab4.data.entity.SubjectLabEntity
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

@Database(entities = [SubjectEntity::class, SubjectLabEntity::class], version = 1)
abstract class Lab4Database : RoomDatabase() {
    abstract val subjectsDao: SubjectDao
    abstract val subjectLabsDao: SubjectLabsDao
}

object DatabaseStorage {
    private val coroutineScope = CoroutineScope(
        SupervisorJob() + Dispatchers.IO + CoroutineExceptionHandler { _, throwable ->
            throwable.printStackTrace()
        },
    )

    private var _database: Lab4Database? = null

    fun getDatabase(context: Context): Lab4Database {
        if (_database != null) return _database as Lab4Database
        else {
            _database = Room.databaseBuilder(
                context,
                Lab4Database::class.java, "lab4Database"
            ).build()

            preloadData()

            return _database as Lab4Database
        }
    }

    private fun preloadData() {
        val listOfSubject = listOf(
            SubjectEntity(id = 1, title = "Розгортання ІКС"),
            SubjectEntity(id = 2, title = "Економіка та підприємництво"),
            SubjectEntity(id = 3, title = "Проєктування мультисервісних ІКС"),
            SubjectEntity(id = 4, title = "Мережева безпека"),
            SubjectEntity(id = 5, title = "Програмування мобільних додатків"),
        )

        val listOfSubjectLabs = listOf(
            SubjectLabEntity(
                id = 1,
                subjectId = 1,
                title = "Лабораторна робота №1.1",
                description = "Розгортання віртуальної машини без GUI",
                comment = "",
                isCompleted = true,
            ),
            SubjectLabEntity(
                id = 2,
                subjectId = 1,
                title = "Лабораторна робота №1.2",
                description = "Створення віртуальної машини за допомогою Vagrant",
                comment = "",
                isCompleted = true,
            ),
            SubjectLabEntity(
                id = 3,
                subjectId = 1,
                title = "Лабораторна робота №2",
                description = "Знайомство з Docker. Запуск контейнеру Hello World",
                inProgress = true,
            ),
            SubjectLabEntity(
                id = 4,
                subjectId = 1,
                title = "Лабораторна робота №3",
                description = "Розширення можливостей роботи з Docker Images",
            ),
            SubjectLabEntity(
                id = 5,
                subjectId = 2,
                title = "Лабораторна робота №1",
                description = "Створення стартапу",
                comment = ""
            ),
            SubjectLabEntity(
                id = 6,
                subjectId = 3,
                title = "Лабораторна робота №1",
                description = "Визначення вимог до розроблюваної інформаційної системи",
                isCompleted = true,
            ),
            SubjectLabEntity(
                id = 7,
                subjectId = 3,
                title = "Лабораторна робота №2",
                description = "Стадії і етапи процесу проектування ІС",
                comment = "",
                isCompleted = true,
            ),
            SubjectLabEntity(
                id = 8,
                subjectId = 4,
                title = "Лабораторна робота №1",
                description = "НАЛАШТУВАННЯ МЕХАНІЗМІВ БЕЗПЕКИ КОМУТАТОРІВ ETHERNET",
                isCompleted = true,
            ),
            SubjectLabEntity(
                id = 9,
                subjectId = 4,
                title = "Лабораторна робота №2",
                description = "ОНОВЛЕННЯ IOS, РЕЗЕРВНЕ КОПІЮВАННЯ ТА ВІДНОВЛЕННЯ НАЛАШТУВАНЬ КОМУТАТОРА З ВИКОРИСТАННЯМ ПРОТОКОЛУ TFTP",
                comment = "",
                isCompleted = true,
            ),
            SubjectLabEntity(
                id = 10,
                subjectId = 5,
                title = "Лабораторна робота №1",
                description = "Інсталяція середовища Android Studio",
                comment = "",
                isCompleted = true,
            ),
            SubjectLabEntity(
                id = 11,
                subjectId = 5,
                title = "Лабораторна робота №2",
                description = "Вивчення макетів (layouts) в Android",
                comment = "",
                isCompleted = true,
            ),
            SubjectLabEntity(
                id = 12,
                subjectId = 5,
                title = "Лабораторна робота №3",
                description = "Вивчення навігаційного компонента (Navigation Component) в Android",
                comment = "",
                isCompleted = true,
            ),
            SubjectLabEntity(
                id = 13,
                subjectId = 5,
                title = "Лабораторна робота №4",
                description = "Вивчення Room бази даних в Android",
                comment = "",
                isCompleted = true,
            ),
        )

        listOfSubject.forEach { subject ->
            coroutineScope.launch {
                _database?.subjectsDao?.addSubject(subject)
            }
        }

        listOfSubjectLabs.forEach { lab ->
            coroutineScope.launch {
                _database?.subjectLabsDao?.addSubjectLab(lab)
            }
        }
    }
}