package com.example.appmasamuscular;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityResultado extends AppCompatActivity {

    private TextView tv_resultado;
    private ImageView imagen_estado;
    private TextView recomendaciones;
    private Button btn_volver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);

        // Referencias UI
        tv_resultado = findViewById(R.id.tv_resultado);
        imagen_estado = findViewById(R.id.imagen_estado);
        recomendaciones = findViewById(R.id.tv_recomendaciones);
        btn_volver = findViewById(R.id.btn_volver);

        // Recibir datos
        String altura1 = getIntent().getStringExtra("altura");
        String peso1 = getIntent().getStringExtra("peso");

        double altura = Double.parseDouble(altura1);
        double peso = Double.parseDouble(peso1);
        double imc = peso / (altura * altura);

        String imcFormateado = String.format("%.2f", imc);

        if (imc < 18.5) {
            tv_resultado.setText(imcFormateado + " - Estás en peso bajo. Debes consumir más proteínas 🍗");
            imagen_estado.setImageResource(R.mipmap.bajo_peso);
            recomendaciones.setText("💡 Recomendaciones:\n" +
                    "- Añade más calorías a tu dieta con alimentos saludables.\n" +
                    "- Haz ejercicios de fuerza para ganar masa muscular.\n" +
                    "- Consulta un nutricionista.");
        } else if (imc >= 18.5 && imc < 24.9) {
            tv_resultado.setText(imcFormateado + " - Estás en peso normal. ¡Sigue así! 💪");
            imagen_estado.setImageResource(R.mipmap.peso_normal);
            recomendaciones.setText("💡 Recomendaciones:\n" +
                    "- Mantén tu rutina de ejercicios 🏃‍♂️\n" +
                    "- Come equilibradamente 🥦🍗\n" +
                    "- Hidrátate y duerme bien.");
        } else if (imc >= 25 && imc < 29.9) {
            tv_resultado.setText(imcFormateado + " - Estás en sobrepeso. Toma medidas 🚴‍♂️");
            imagen_estado.setImageResource(R.mipmap.sobrepeso);
            recomendaciones.setText("💡 Recomendaciones:\n" +
                    "- Reduce azúcares y grasas procesadas 🍩❌\n" +
                    "- Haz actividad física regular.\n" +
                    "- Come con moderación y balance.");
        } else {
            tv_resultado.setText(imcFormateado + " - Alerta de obesidad. ¡Actúa ya! ⚠️");
            imagen_estado.setImageResource(R.mipmap.obesidad);
            recomendaciones.setText("💡 Recomendaciones:\n" +
                    "- Visita un especialista en nutrición 🥗\n" +
                    "- Comienza caminatas diarias 🚶‍♀️\n" +
                    "- Evita ultraprocesados y controla tu ingesta.");
        }

        Toast.makeText(this, "IMC: " + imcFormateado, Toast.LENGTH_LONG).show();

        // Acción de botón volver
        btn_volver.setOnClickListener(v -> finish());
    }
}
