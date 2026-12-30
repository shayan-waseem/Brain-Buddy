package com.brainbuddy.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;
import com.brainbuddy.app.utils.Validation;

public class AuthActivity extends AppCompatActivity {
    private boolean passwordVisible;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);
        EditText email = findViewById(R.id.edit_email);
        EditText password = findViewById(R.id.edit_password);
        TextView togglePassword = findViewById(R.id.text_password_toggle);
        Button login = findViewById(R.id.button_login);
        findViewById(R.id.button_demo).setOnClickListener(v -> loginAsDemo());

        togglePassword.setOnClickListener(v -> {
            passwordVisible = !passwordVisible;
            password.setInputType(passwordVisible
                    ? InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                    : InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            password.setSelection(password.getText().length());
            togglePassword.setText(passwordVisible ? "Hide" : "Show");
        });

        login.setOnClickListener(v -> {
            if (!Validation.validEmail(email.getText().toString().trim())) {
                email.setError("Use a valid university or demo email");
                return;
            }
            if (!Validation.validPassword(password.getText().toString())) {
                password.setError("Password must be at least 6 characters");
                return;
            }
            loginAsDemo();
        });
    }

    private void loginAsDemo() {
        getSharedPreferences("brain_buddy", MODE_PRIVATE).edit()
                .putBoolean("logged_in", true)
                .putInt("student_id", 1)
                .apply();
        Toast.makeText(this, "Welcome back, Shayan", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
