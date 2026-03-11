package com.example.testtask_forpm.di

import com.example.domain.usecase.GetLastUserUseCase
import com.example.domain.usecase.SaveUserUseCase
import com.example.feature_login.viewmodel.LoginViewModel
import com.example.feature_result.viewmodel.ResultViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {

    factory {
        SaveUserUseCase(get())
    }

    factory {
        GetLastUserUseCase(get())
    }

    viewModel {
        LoginViewModel(get())
    }

    viewModel {
        ResultViewModel(get())
    }

}