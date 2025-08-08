package com.example.raflylumuttest.di


import com.example.raflylumuttest.data.remote.RemoteDataSource
import com.example.raflylumuttest.data.repository.TodoRepositoryImpl
import com.example.raflylumuttest.domain.repository.TodoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {

    @Singleton
    @Provides
    fun provideRepository(
        remoteDataSource: RemoteDataSource
    ): TodoRepository {
        return TodoRepositoryImpl(remoteDataSource)
    }
}