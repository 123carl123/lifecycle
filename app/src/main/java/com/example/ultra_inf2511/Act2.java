package com.example.ultra_inf2511;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class Act2 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.act2);
        EditText edtText = findViewById(R.id.edtText);
        TextView txtDisplay = findViewById(R.id.txtDisplay);
        Button btnDisplay = findViewById(R.id.btnDisplay);
        Button btnClear = findViewById(R.id.btnClear);


        btnDisplay.setOnClickListener(v -> {
            String name = edtText.getText().toString().trim();
            if(name.isEmpty()){
                Toast.makeText(this,"Enter your Name", Toast.LENGTH_SHORT).show();
            } else {
                txtDisplay.setText("Welcome to Android Studio !,  " + name + "!");
            }
        });

        btnClear.setOnClickListener(v -> {
            edtText.setText("");
            txtDisplay.setText("");
        });

        btnClear.setOnLongClickListener(v -> {
            Toast.makeText(this, "Reset button", Toast.LENGTH_SHORT).show();
            return true;
        });
    }
}
