package com.example.mindlink20;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class SignUpActivity extends AppCompatActivity {

    EditText nameSignUp, emailSignUp, passwordSignUp;
    Button btnSignUp;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        auth = FirebaseAuth.getInstance();

        nameSignUp = findViewById(R.id.name_signup);
        emailSignUp = findViewById(R.id.email_signup);
        passwordSignUp = findViewById(R.id.password_signup);
        btnSignUp = findViewById(R.id.btn_signup);

        btnSignUp.setOnClickListener(v -> registerUser());

        findViewById(R.id.txt_to_signin).setOnClickListener(v -> {
            startActivity(new Intent(SignUpActivity.this, SignInActivity.class));
            finish();
        });
    }

    private void registerUser() {

        String name = nameSignUp.getText().toString().trim();
        String email = emailSignUp.getText().toString().trim();
        String pass = passwordSignUp.getText().toString().trim();

        // VALIDASI
        if (TextUtils.isEmpty(name)) {
            nameSignUp.setError("Name required");
            return;
        }
        if (TextUtils.isEmpty(email)) {
            emailSignUp.setError("Email required");
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailSignUp.setError("Invalid Email");
            return;
        }
        if (TextUtils.isEmpty(pass)) {
            passwordSignUp.setError("Password required");
            return;
        }
        if (pass.length() < 6) {
            passwordSignUp.setError("Min 6 characters");
            return;
        }

        // REGISTER
        auth.createUserWithEmailAndPassword(email, pass)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {

                        Toast.makeText(this, "Account Created!", Toast.LENGTH_SHORT).show();

                        // Move to Sign In or Home
                        Intent i = new Intent(SignUpActivity.this, SignInActivity.class);
                        startActivity(i);
                        finish();

                    } else {
                        Toast.makeText(this,
                                "Failed: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}
