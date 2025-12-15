package com.example.myapptarea;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Task.class, Category.class, Note.class}, version = 2)
public abstract class DataBase extends RoomDatabase {

    private static DataBase instance;

    public abstract TaskDao taskDao();
    public abstract CategoryDao categoryDao();
    public abstract NoteDao noteDao();


    public static synchronized DataBase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            DataBase.class, "task_db")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}