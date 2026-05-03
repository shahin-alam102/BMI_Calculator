package com.voxo.bmitracker;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface BMIDao {

    @Insert
    void insert(BMIEntity entity);

    @Query("SELECT * FROM bmi_history ORDER BY timestamp DESC")
    List<BMIEntity> getAllHistory();

    @Query("DELETE FROM bmi_history")
    void deleteAll();
}
