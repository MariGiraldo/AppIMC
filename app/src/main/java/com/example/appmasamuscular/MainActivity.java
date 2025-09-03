package com.example.appmasamuscular;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText et_altura;
    private EditText et_peso;
    private Button btn_calcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Conectar con la interfaz
        et_altura = findViewById(R.id.txt_Altura);
        et_peso = findViewById(R.id.txt_peso);
        btn_calcular = findViewById(R.id.btn_calcular);

        btn_calcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CalcularIMC();
            }
        });
    }

    public void CalcularIMC() {
        String altura = et_altura.getText().toString();
        String peso = et_peso.getText().toString();

        Intent intent = new Intent(MainActivity.this, ActivityResultado.class);
        intent.putExtra("altura", altura);
        intent.putExtra("peso", peso);
        startActivity(intent);
        et_peso.setText("");
        et_altura.setText("");
    }
}
