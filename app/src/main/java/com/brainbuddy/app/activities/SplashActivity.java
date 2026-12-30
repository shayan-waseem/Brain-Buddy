package com.brainbuddy.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            boolean onboarded = getSharedPreferences("brain_buddy", MODE_PRIVATE)
                    .getBoolean("onboarded", false);
            boolean loggedIn = getSharedPreferences("brain_buddy", MODE_PRIVATE)
                    .getBoolean("logged_in", false);
            Intent intent = new Intent(this, onboarded
                    ? (loggedIn ? MainActivity.class : AuthActivity.class)
                    : OnboardingActivity.class);
            startActivity(intent);
            finish();
        }, 900);
    }
}
