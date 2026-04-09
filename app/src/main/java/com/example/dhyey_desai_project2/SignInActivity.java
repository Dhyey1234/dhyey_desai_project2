package com.example.dhyey_desai_project2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class SignInActivity extends AppCompatActivity {

    private EditText emailEditText, passwordEditText, confirmPasswordEditText;
    private Button signUpButton, loginButton;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signin_activity);

        mAuth = FirebaseAuth.getInstance();

        emailEditText = findViewById(R.id.semail);
        passwordEditText = findViewById(R.id.spassword);
        confirmPasswordEditText = findViewById(R.id.srpassword);
        signUpButton = findViewById(R.id.signin);
        loginButton = findViewById(R.id.login);

        signUpButton.setOnClickListener(v -> registerUser());
        loginButton.setOnClickListener(v -> navigateToLogin());
    }

    private void registerUser() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString();
        String confirmPassword = confirmPasswordEditText.getText().toString();

        // Empty field validation
        if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Email format validation
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show();
            return;
        }

        // Password length validation
        if (password.length() < 8) {
            Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        // Password alphanumeric check
        if (!password.matches("^(?=.*[a-zA-Z])(?=.*\\d).+$")) {
            Toast.makeText(this, "Password must contain letters and numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        // Confirm password match
        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        // Firebase registration
        signUpButton.setEnabled(false); // disable to prevent multiple taps
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    signUpButton.setEnabled(true);
                    if (task.isSuccessful()) {
                        Toast.makeText(SignInActivity.this, "Welcome to Body & care works", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(SignInActivity.this, DashboardActivity.class));
                        finish();
                    } else {
                        Toast.makeText(SignInActivity.this, "Registration failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void navigateToLogin() {
        finish(); // Go back to LoginActivity
    }
}
