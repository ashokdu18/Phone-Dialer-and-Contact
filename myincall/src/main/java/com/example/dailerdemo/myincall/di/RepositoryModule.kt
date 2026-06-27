package com.example.dailerdemo.myincall.di


import com.example.dailerdemo.myincall.domain.CallRepository
import com.example.dailerdemo.myincall.domain.CallRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindCallRepository(
        impl: CallRepositoryImpl
    ): CallRepository
}