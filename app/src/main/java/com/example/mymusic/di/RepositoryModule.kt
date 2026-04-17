package com.example.mymusic.di

import com.example.mymusic.data.repository.PosterRepositoryImpl
import com.example.mymusic.domain.repository.PosterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPosterRepository(impl: PosterRepositoryImpl): PosterRepository
}
