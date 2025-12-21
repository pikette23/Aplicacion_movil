package com.example.feedback1;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private UserDAO userDAO;
    private ListView userListView;
    private TextView welcomeText;
    private UserAdapter adapter;
    private List<User> users;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        // Inicializar base de datos
        AppDatabase db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "user-database")
                .allowMainThreadQueries()
                .build();

        userDAO = db.userDAO();
        // ListView de usuarios
        userListView = findViewById(R.id.userListView);
        users = userDAO.getAllUsers();

        adapter = new UserAdapter(this, users);
        userListView.setAdapter(adapter);

        // Editar con click normal
        userListView.setOnItemClickListener((parent, view, position, id) -> {
            User user = users.get(position);
            EditText input = new EditText(MainActivity.this);
            input.setHint("Nueva contraseña");

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Editar usuario")
                    .setView(input)
                    .setPositiveButton("Guardar", (dialog, which) -> {
                        String newPassword = input.getText().toString().trim();
                        user.setPassword(newPassword);
                        userDAO.updatePassword(user.getUsername(),user.getPassword());
                        adapter.notifyDataSetChanged();
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });

        // Eliminar con long click
        userListView.setOnItemLongClickListener((parent, view, position, id) -> {
            User user = users.get(position);
            userDAO.delete(user); users.remove(position);
            adapter.notifyDataSetChanged();
            return true;
        });


    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        if (item.getItemId() == R.id.menu_about) {
            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Acerca de")
                    .setMessage("Feedback1\nAutor: Robert\nVersión: 1.0")
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        } else if (item.getItemId() == R.id.menu_logout) {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


}