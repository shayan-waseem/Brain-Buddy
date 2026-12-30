package com.brainbuddy.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;

public class OnboardingActivity extends AppCompatActivity {
    private int step;
    private final String[] titles = {
            "Learn better together",
            "Find your study circle",
            "Stay organized",
            "Share knowledge"
    };
    private final String[] descriptions = {
            "Discover students who share your academic interests.",
            "Join collaborative study groups and meet compatible partners.",
            "Plan study sessions and keep every deadline visible.",
            "Exchange resources and resolve subject questions offline."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);
        TextView title = findViewById(R.id.text_onboarding_title);
        TextView body = findViewById(R.id.text_onboarding_body);
        TextView count = findViewById(R.id.text_onboarding_count);
        Button next = findViewById(R.id.button_next);
        findViewById(R.id.button_skip).setOnClickListener(v -> finishOnboarding());
        next.setOnClickListener(v -> {
            step++;
            if (step >= titles.length) {
                finishOnboarding();
                return;
            }
            title.setText(titles[step]);
            body.setText(descriptions[step]);
            count.setText((step + 1) + " / " + titles.length);
            next.setText(step == titles.length - 1 ? "Get started" : "Continue");
        });
    }

    private void finishOnboarding() {
        getSharedPreferences("brain_buddy", MODE_PRIVATE).edit()
                .putBoolean("onboarded", true).apply();
        startActivity(new Intent(this, AuthActivity.class));
        finish();
    }
}
