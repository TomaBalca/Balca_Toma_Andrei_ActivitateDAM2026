package com.example.seminarul_4;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Butoi.class}, version = 1, exportSchema = false)
public abstract class ButoiBD extends RoomDatabase {

    private static final String NUME_BD = "butoaie.db";
    private static ButoiBD instanta;

    public abstract ButoiDAO getButoiDAO();

    public static synchronized ButoiBD getInstance(Context context) {
        if (instanta == null) {
            instanta = Room.databaseBuilder(context.getApplicationContext(), ButoiBD.class, NUME_BD)
                    .allowMainThreadQueries()
                    .build();
        }
        return instanta;
    }
}

