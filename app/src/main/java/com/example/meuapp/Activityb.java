package com.example.meuapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activityb extends AppCompatActivity {

    TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activityb);
        Button bfechar=findViewById(R.id.button_finish);
        textView=findViewById(R.id.tvMsg);
        String txt=getIntent().getExtras().getString("msg");
        textView.setText(txt);

        bfechar.setOnClickListener(v -> {
            finish();
        });
    }
}