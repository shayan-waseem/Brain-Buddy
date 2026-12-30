package com.brainbuddy.app.activities;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;

public class ProfileEditorActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editor);
        ((TextView)findViewById(R.id.editor_title)).setText("Edit student profile");
        ((EditText)findViewById(R.id.editor_name)).setText("Shayan Ali");
        ((EditText)findViewById(R.id.editor_subject)).setText("Software Engineering");
        ((EditText)findViewById(R.id.editor_description)).setText("Data Structures and Algorithms, Database Systems");
        ((EditText)findViewById(R.id.editor_extra)).setText("Both • Weekdays after 4 PM");
        findViewById(R.id.editor_private).setVisibility(android.view.View.GONE);
        findViewById(R.id.editor_save).setOnClickListener(v -> {
            getSharedPreferences("brain_buddy", MODE_PRIVATE).edit()
                    .putString("profile_name", ((EditText)findViewById(R.id.editor_name)).getText().toString())
                    .apply();
            Toast.makeText(this, "Profile updated locally", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
