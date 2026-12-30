package com.brainbuddy.app.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;
import com.brainbuddy.app.repositories.BrainBuddyRepository;

public class NotificationActivity extends AppCompatActivity {
    private BrainBuddyRepository repository;
    private TextView output;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(48,48,48,48);
        root.setBackgroundColor(getResources().getColor(R.color.background, getTheme()));
        TextView title = new TextView(this);
        title.setText("Notifications");
        title.setTextSize(24);
        title.setTextColor(getResources().getColor(R.color.text_primary, getTheme()));
        root.addView(title);
        Button clear = new Button(this);
        clear.setText("Mark all as read");
        root.addView(clear);
        output = new TextView(this);
        output.setTextColor(getResources().getColor(R.color.text_primary, getTheme()));
        output.setPadding(32,32,32,32);
        output.setBackgroundResource(R.drawable.bg_card);
        root.addView(output);
        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);

        repository = new BrainBuddyRepository(this);
        clear.setOnClickListener(v -> repository.execute(() -> {
            repository.markNotificationsRead();
            loadNotifications();
        }));
    }

    @Override protected void onResume() {
        super.onResume();
        if (repository != null) loadNotifications();
    }

    private void loadNotifications() {
        repository.execute(() -> {
            java.util.List<String> items = repository.getNotifications();
            runOnUiThread(() -> output.setText(
                    items.isEmpty() ? "No notifications." : String.join("\n\n", items)));
        });
    }
}
