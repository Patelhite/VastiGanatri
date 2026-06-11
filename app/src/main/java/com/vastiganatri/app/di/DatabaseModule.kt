package com.vastiganatri.app.di

import android.content.Context
import androidx.room.Room
import com.vastiganatri.app.data.local.AppDatabase
import com.vastiganatri.app.data.local.dao.FamilyDao
import com.vastiganatri.app.data.local.dao.MemberDao
import com.vastiganatri.app.data.local.dao.PlotDao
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
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "vasti_ganatri_db"
        ).build()
    }

    @Provides
    fun providePlotDao(database: AppDatabase): PlotDao = database.plotDao()

    @Provides
    fun provideFamilyDao(database: AppDatabase): FamilyDao = database.familyDao()

    @Provides
    fun provideMemberDao(database: AppDatabase): MemberDao = database.memberDao()
}
