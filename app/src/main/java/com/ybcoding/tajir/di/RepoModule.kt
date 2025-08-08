package com.ybcoding.tajir.di

import com.ybcoding.tajir.auth.data.AuthRepoImpl
import com.ybcoding.tajir.auth.domain.repo.AuthRepo
import com.ybcoding.tajir.main.data.MainRepoImpl
import com.ybcoding.tajir.main.data.MapboxRepoImpl
import com.ybcoding.tajir.main.domain.repo.MainRepo
import com.ybcoding.tajir.main.domain.use_cases.MapboxRepo
import org.koin.android.ext.koin.androidContext
import org.koin.core.qualifier.StringQualifier
import org.koin.dsl.module

val repoModule = module {
    single<AuthRepo> {
        AuthRepoImpl(
            get(StringQualifier("my-api-call")),
            get()
        )
    }
    single<MainRepo> {
        MainRepoImpl(
            get(StringQualifier("my-api-call")),
            get(StringQualifier("api-datastore")),
            get(),
            get(),
        )
    }
    single<MapboxRepo> {
        MapboxRepoImpl(
            androidContext(),
            get(),
        )
    }
}