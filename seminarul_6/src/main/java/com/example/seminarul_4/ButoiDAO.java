package com.example.seminarul_4;

import androidx.room.Dao;
import androidx.room.Insert;

@Dao
public interface ButoiDAO {

    @Insert
    long insertButoi(Butoi butoi);
}
