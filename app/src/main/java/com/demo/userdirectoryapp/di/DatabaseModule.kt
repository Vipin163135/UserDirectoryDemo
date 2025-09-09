package com.demo.userdirectoryapp.di

import android.content.Context
import androidx.room.Room
import com.demo.userdirectoryapp.database.AppDatabase
import com.demo.userdirectoryapp.database.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDb(@ApplicationContext ctx: Context): AppDatabase =
        Room.databaseBuilder(ctx, AppDatabase::class.java, "users.db").build()


    @Provides fun provideDao(db: AppDatabase): UserDao = db.userDao()
}