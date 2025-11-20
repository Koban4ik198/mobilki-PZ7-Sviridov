package com.example.newtaskinthepara;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Находим все кнопки и добавляем переход
        setupButtonClick(R.id.button6);
        setupButtonClick(R.id.button2);
        setupButtonClick(R.id.button3);
        setupButtonClick(R.id.button4);
        setupButtonClick(R.id.button5);
        setupButtonClick(R.id.button12);
        setupButtonClick(R.id.button13);
        setupButtonClick(R.id.button14);
        setupButtonClick(R.id.button15);
        setupButtonClick(R.id.button16);
    }

    private void setupButtonClick(int buttonId) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, people_activity.class);
            startActivity(intent);
        });
    }
}