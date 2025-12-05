package com.example.mindlink20;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.auth.api.signin.*;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.*;
import com.google.firebase.auth.FirebaseAuth;

public class SignInActivity extends AppCompatActivity {

    EditText emailSignIn, passwordSignIn;
    Button btnSignIn;
    TextView forgotPassword;
    LinearLayout btnGoogle;

    FirebaseAuth auth;

    GoogleSignInClient googleClient;
    private static final int RC_GOOGLE = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);
        auth = FirebaseAuth.getInstance();

        emailSignIn = findViewById(R.id.email_signin);
        passwordSignIn = findViewById(R.id.password_signin);
        btnSignIn = findViewById(R.id.btn_signin);
        btnGoogle = findViewById(R.id.btn_google);
        forgotPassword = findViewById(R.id.txt_forgot);

        btnSignIn.setOnClickListener(v -> loginEmail());
        forgotPassword.setOnClickListener(v -> openForgotPage());
        btnGoogle.setOnClickListener(v -> loginGoogle());

        // Google Sign-In Config
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken("262142196250-heeemb12d93q66mgse7af3nfurtspjsb.apps.googleusercontent.com")
                .requestEmail()
                .build();

        googleClient = GoogleSignIn.getClient(this, gso);

        forgotPassword.setOnClickListener(v -> {
            Intent i = new Intent(SignInActivity.this, ForgotPasswordActivity.class);
            startActivity(i);
        });

        TextView toSignUp = findViewById(R.id.txt_to_signup);
        toSignUp.setOnClickListener(v -> {
            Intent i = new Intent(SignInActivity.this, SignUpActivity.class);
            startActivity(i);
        });

    }

    private void loginEmail() {
        String email = emailSignIn.getText().toString();
        String pass = passwordSignIn.getText().toString();

        if (TextUtils.isEmpty(email)) {
            emailSignIn.setError("Email required");
            return;
        }
        if (TextUtils.isEmpty(pass)) {
            passwordSignIn.setError("Password required");
            return;
        }

        auth.signInWithEmailAndPassword(email, pass)
                .addOnSuccessListener(r -> {
                    startActivity(new Intent(SignInActivity.this, HomeActivity.class));
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void loginGoogle() {
        Intent intent = googleClient.getSignInIntent();
        startActivityForResult(intent, RC_GOOGLE);
    }

    private void openForgotPage() {
        startActivity(new Intent(SignInActivity.this,ForgotPasswordActivity.class));
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);

        if (req == RC_GOOGLE) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);

            try {
                GoogleSignInAccount account = task.getResult(ApiException.class);
                firebaseGoogleLogin(account.getIdToken());
            } catch (Exception e) {
                Toast.makeText(this, "Google sign in failed", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void firebaseGoogleLogin(String idToken) {
        AuthCredential credential = GoogleAuthProvider.getCredential(idToken, null);
        auth.signInWithCredential(credential)
                .addOnSuccessListener(r -> {
                    startActivity(new Intent(SignInActivity.this, WelcomeActivity.class));
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Auth failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

}
