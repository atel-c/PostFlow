package fr.atelc.postflow.data.local

import android.content.Context
import androidx.room.Room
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
    fun provideDatabase(
        @ApplicationContext context: Context
        ): PostDatabase {
        return Room.databaseBuilder(
            context,
            PostDatabase::class.java,
            "posts_db"
            ).build()
        }
     @Provides
     @Singleton
     fun providePostDao(database: PostDatabase): PostDao {
         return database.postDao()
    }
}