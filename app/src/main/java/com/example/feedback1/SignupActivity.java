package com.example.feedback1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;


public class SignupActivity extends AppCompatActivity {
    private EditText signupUsername;
    private EditText signupPassword;
    private Button signUpButtom;
    private UserDAO userDAO;
    private CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);
        // Inicializar base de datos
        AppDatabase db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "user-database")
                .allowMainThreadQueries() // solo para pruebas
                .build();

        userDAO = db.userDAO();
        //Campos
        signupUsername = findViewById(R.id.signupUsername);
        signupPassword = findViewById(R.id.signupPassword);
        signUpButtom = findViewById(R.id.singupButton);
        checkBox = findViewById(R.id.checkBoxActive);
    }
    public void onClickSignUp(View v){
        String username = signupUsername.getText().toString().trim();
        String password = signupPassword.getText().toString().trim();
        boolean confirmarCheck = checkBox.isChecked();
        if(username.isEmpty() || password.isEmpty() || !confirmarCheck){
            Toast.makeText(SignupActivity.this, "Complete los campos",Toast.LENGTH_SHORT).show();
        }else {
            User newUser = new User(username,password);
            userDAO.insert(newUser);
            Toast.makeText(SignupActivity.this, "Se ha registrado correctamente",Toast.LENGTH_SHORT).show();
            // Redirigir al LoginActivity
            Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }
    }
    public void onClickTextView(View v){
        Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}