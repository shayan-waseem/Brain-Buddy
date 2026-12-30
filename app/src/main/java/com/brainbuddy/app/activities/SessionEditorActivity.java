package com.brainbuddy.app.activities;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;
import com.brainbuddy.app.models.StudySession;
import com.brainbuddy.app.repositories.BrainBuddyRepository;
import com.brainbuddy.app.utils.Validation;

public class SessionEditorActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editor);
        ((TextView)findViewById(R.id.editor_title)).setText("Schedule study session");
        ((EditText)findViewById(R.id.editor_name)).setHint("Topic");
        ((EditText)findViewById(R.id.editor_subject)).setHint("Subject");
        ((EditText)findViewById(R.id.editor_description)).setHint("Date, for example: Friday, 3:00 PM");
        ((EditText)findViewById(R.id.editor_extra)).setHint("Meeting location or link");
        CheckBox inPerson = findViewById(R.id.editor_private);
        inPerson.setText("In-person session");
        findViewById(R.id.editor_save).setOnClickListener(v -> save());
    }
    private void save() {
        String topic = ((EditText)findViewById(R.id.editor_name)).getText().toString().trim();
        String subject = ((EditText)findViewById(R.id.editor_subject)).getText().toString().trim();
        String date = ((EditText)findViewById(R.id.editor_description)).getText().toString().trim();
        String location = ((EditText)findViewById(R.id.editor_extra)).getText().toString().trim();
        boolean inPerson = ((CheckBox)findViewById(R.id.editor_private)).isChecked();
        if (Validation.isBlank(topic) || Validation.isBlank(subject) || Validation.isBlank(date)) {
            Toast.makeText(this, "Topic, subject and date are required", Toast.LENGTH_SHORT).show();
            return;
        }
        StudySession session = new StudySession(0, subject, topic, date, inPerson ? "In-person" : "Online",
                Validation.isBlank(location) ? "Meeting link to be confirmed" : location, 0, 1);
        BrainBuddyRepository repository = new BrainBuddyRepository(this);
        repository.execute(() -> {
            long id = repository.insertSession(session);
            runOnUiThread(() -> {
                if (id > 0) { Toast.makeText(this, "Session scheduled", Toast.LENGTH_SHORT).show(); finish(); }
                else Toast.makeText(this, "Could not save session", Toast.LENGTH_SHORT).show();
            });
        });
    }
}
