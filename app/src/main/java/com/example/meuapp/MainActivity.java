package com.example.meuapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView imageview;
    Button btnCalcular;
    EditText peso;
    EditText altura;
    TextView resul,classi;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCalcular=findViewById(R.id.btnCalcular);
        peso=findViewById(R.id.peso);
        altura=findViewById(R.id.altura);
        resul=findViewById(R.id.resul);

        btnCalcular.setOnClickListener(v ->{
            String pesoStr = peso.getText().toString();
            String alturaStr = altura.getText().toString();

            float valorPeso = Float.parseFloat(pesoStr);
            float valorAltura = Float.parseFloat(alturaStr);

            float IMC = (valorPeso/(valorAltura*valorAltura));
            resul.setText(String.format("IMC: %.2f", IMC));

        });

    }
}