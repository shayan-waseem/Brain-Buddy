package com.brainbuddy.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.OvershootInterpolator;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        View logo = findViewById(R.id.splash_logo);
        View title = findViewById(R.id.splash_title);
        View tagline = findViewById(R.id.splash_tagline);
        logo.setAlpha(0f);
        logo.setScaleX(0.75f);
        logo.setScaleY(0.75f);
        title.setAlpha(0f);
        title.setTranslationY(12f);
        tagline.setAlpha(0f);
        logo.animate().alpha(1f).scaleX(1f).scaleY(1f)
                .setDuration(650).setInterpolator(new OvershootInterpolator()).start();
        title.animate().alpha(1f).translationY(0f).setStartDelay(160).setDuration(400).start();
        tagline.animate().alpha(1f).setStartDelay(300).setDuration(400).start();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(this, AuthActivity.class);
            startActivity(intent);
            finish();
        }, 1100);
    }
}
