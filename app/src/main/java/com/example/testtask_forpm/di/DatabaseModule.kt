package com.example.testtask_forpm.di

import androidx.room.Room
import com.example.data.local.AppDatabase
import org.koin.dsl.module

val databaseModule = module {

    single {
        Room.databaseBuilder(
            get(),
            AppDatabase::class.java,
            "app_db"
        ).build()
    }

    single {
        get<AppDatabase>().userDao()
    }

}