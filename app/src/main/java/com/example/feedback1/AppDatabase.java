package com.example.feedback1;

import androidx.room.Database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

/*Esta clase es la que dice a Room qué entidades y DAOs pertenecen a la base de datos*/
@Database(entities = {User.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract UserDAO userDAO();
}



