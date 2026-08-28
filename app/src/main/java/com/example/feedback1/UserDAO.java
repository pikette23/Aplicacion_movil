package com.example.feedback1;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import java.util.List;

@Dao
public interface UserDAO {

    // CREATE: Registrar usuario
    @Insert
    void insert(User user);

    // READ: Validar login
    @Query("SELECT * FROM User WHERE username = :username AND password = :password LIMIT 1")
    User login(String username, String password);

    // READ: Listar todos los usuarios
    @Query("SELECT * FROM User")
    List<User> getAllUsers();

    // UPDATE: Cambiar contraseña
    @Query("UPDATE User SET password = :newPassword WHERE username = :username")
    void updatePassword(String username, String newPassword);

    // DELETE: Eliminar usuario
    @Delete
    void delete(User user);
}