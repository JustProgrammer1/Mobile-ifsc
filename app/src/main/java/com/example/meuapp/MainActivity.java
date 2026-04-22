package com.example.meuapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button b;
    EditText editText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        getString(R.string.app_name);
        editText=findViewById(R.id.editText);

        b=findViewById(R.id.button);
        b.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), Activityb.class);
            String msg=editText.getText().toString();

            intent.putExtra("msg",msg);
            startActivity(intent);
        });
    }
}