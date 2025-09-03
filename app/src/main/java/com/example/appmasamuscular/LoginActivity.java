package com.example.appmasamuscular;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;


public class LoginActivity extends AppCompatActivity {
    public EditText et_usuario, et_password;
    public Button btn_inicios;
    // Datos de usuarios definidos (usuario -> contraseña)
    HashMap<String, String> usuarios = new HashMap<String, String>() {{
        put("Maria", "1234");
        put("Andrea", "12345");
        put("Juan", "123456");
        put("Camilo", "1234567");
        put("Leidy", "4321");
    }};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        et_usuario = (EditText) findViewById(R.id.et_Usuario);
        et_password = (EditText) findViewById(R.id.et_password);
        btn_inicios= (Button)findViewById(R.id.btn_InicioS);

        btn_inicios.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String usuario = et_usuario.getText().toString().trim();
                String contrasena = et_password.getText().toString().trim();

                if (usuarios.containsKey(usuario)) {
                    if (usuarios.get(usuario).equals(contrasena)) {
                        // Usuario y contraseña correctos
                        Toast.makeText(LoginActivity.this, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                        startActivity(intent);
                        finish();  // Cierra la actividad de login
                    } else {
                        Toast.makeText(LoginActivity.this, "Contraseña incorrecta", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(LoginActivity.this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}


