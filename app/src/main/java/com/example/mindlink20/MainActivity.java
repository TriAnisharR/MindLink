package com.example.mindlink20;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Langsung arahkan ke Welcome Screen
        startActivity(new Intent(MainActivity.this, WelcomeActivity.class));
        finish();
    }
}
