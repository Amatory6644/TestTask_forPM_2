package com.example.testtask_forpm.app

import android.app.Application
import com.example.testtask_forpm.di.databaseModule
import com.example.testtask_forpm.di.repositoryModule
import com.example.testtask_forpm.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(
                databaseModule,
                repositoryModule,
                viewModelModule
            )
        }
    }
}