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
import com.brainbuddy.app.repositories.BrainBuddyRepository;
import com.brainbuddy.app.utils.Validation;
import com.google.android.material.textfield.TextInputLayout;

public class AuthActivity extends AppCompatActivity {
    private boolean passwordVisible;
    private boolean creatingProfile;
    private TextInputLayout nameField;
    private EditText name;
    private EditText email;
    private EditText password;
    private TextView title;
    private TextView subtitle;
    private TextView modeSwitch;
    private Button submit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);
        nameField = findViewById(R.id.field_name);
        name = findViewById(R.id.edit_name);
        email = findViewById(R.id.edit_email);
        password = findViewById(R.id.edit_password);
        title = findViewById(R.id.text_auth_title);
        subtitle = findViewById(R.id.text_auth_subtitle);
        modeSwitch = findViewById(R.id.text_mode_switch);
        submit = findViewById(R.id.button_login);
        TextView togglePassword = findViewById(R.id.text_password_toggle);
        findViewById(R.id.button_guest).setOnClickListener(v -> continueAsGuest());
        modeSwitch.setOnClickListener(v -> {
            creatingProfile = !creatingProfile;
            updateMode();
        });

        togglePassword.setOnClickListener(v -> {
            passwordVisible = !passwordVisible;
            password.setInputType(passwordVisible
                    ? InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                    : InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            password.setSelection(password.getText().length());
            togglePassword.setText(passwordVisible ? "Hide" : "Show");
            togglePassword.setContentDescription(passwordVisible ? "Hide password" : "Show password");
        });

        submit.setOnClickListener(v -> submit());
    }

    private void updateMode() {
        nameField.setVisibility(creatingProfile ? android.view.View.VISIBLE : android.view.View.GONE);
        title.setText(creatingProfile ? "Create your profile" : "Welcome back");
        subtitle.setText(creatingProfile
                ? "Just the basics to get started."
                : "Sign in to continue learning with your campus community.");
        submit.setText(creatingProfile ? "Create account" : "Sign in");
        modeSwitch.setText(creatingProfile
                ? "Already have an account? Sign in"
                : "New here? Create account");
    }

    private void submit() {
        name.setError(null);
        email.setError(null);
        password.setError(null);
        String displayName = name.getText().toString().trim();
        String emailAddress = email.getText().toString().trim();
        if (creatingProfile && Validation.isBlank(displayName)) {
            name.setError("Enter your name");
            return;
        }
        if (!Validation.validEmail(emailAddress)) {
            email.setError("Enter a valid email address");
            return;
        }
        if (!Validation.validPassword(password.getText().toString())) {
            password.setError("Use at least 6 characters");
            return;
        }

        if (creatingProfile) {
            BrainBuddyRepository repository = new BrainBuddyRepository(this);
            repository.execute(() -> {
                int updated = repository.updateStudentName(1, displayName);
                runOnUiThread(() -> {
                    if (updated > 0) {
                        getSharedPreferences("brain_buddy", MODE_PRIVATE).edit()
                                .putBoolean("profile_complete", false).apply();
                        completeSignIn(true);
                    } else Toast.makeText(this, "Could not save your profile", Toast.LENGTH_SHORT).show();
                });
            });
        } else {
            completeSignIn(false);
        }
    }

    private void completeSignIn(boolean createdProfile) {
        android.content.SharedPreferences preferences = getSharedPreferences("brain_buddy", MODE_PRIVATE);
        preferences.edit()
                .putBoolean("logged_in", true)
                .putBoolean("guest_mode", false)
                .putInt("student_id", 1)
                .apply();
        Toast.makeText(this, createdProfile
                ? "Local demo profile ready" : "Demo sign-in complete", Toast.LENGTH_SHORT).show();
        openMain();
    }

    private void continueAsGuest() {
        getSharedPreferences("brain_buddy", MODE_PRIVATE).edit()
                .putBoolean("logged_in", false)
                .putBoolean("guest_mode", true)
                .putInt("student_id", 1)
                .apply();
        openMain();
    }

    private void openMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
