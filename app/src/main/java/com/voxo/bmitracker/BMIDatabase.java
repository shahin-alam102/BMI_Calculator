package com.voxo.bmitracker;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;

@Database(entities = {BMIEntity.class}, version = 1, exportSchema = false)
public abstract class BMIDatabase extends RoomDatabase {

    public abstract BMIDao bmiDao();

    private static BMIDatabase instance;

    public static synchronized BMIDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            BMIDatabase.class, "bmi_database")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
