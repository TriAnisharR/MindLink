package com.example.mindlink20;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;

public class WelcomeActivity extends AppCompatActivity {

    Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        new Handler().postDelayed(() -> {
            Intent intent = new Intent(new Intent(WelcomeActivity.this, HomeActivity.class));
            startActivity(intent);
            finish();
        }, 2000);

        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            // Intent Explicit: Pindah ke Activity lain
            Intent intent = new Intent(WelcomeActivity.this, HomeActivity.class);
            startActivity(intent);
        });
    }
}
