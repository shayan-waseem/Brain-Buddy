package com.brainbuddy.app.activities;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;
import com.brainbuddy.app.models.StudyGroup;
import com.brainbuddy.app.repositories.BrainBuddyRepository;
import com.brainbuddy.app.utils.Validation;

public class GroupEditorActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editor);
        ((TextView)findViewById(R.id.editor_title)).setText("Create study group");
        ((EditText)findViewById(R.id.editor_name)).setHint("Group name");
        EditText memberLimit = findViewById(R.id.editor_extra);
        memberLimit.setHint("Maximum members");
        memberLimit.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        findViewById(R.id.editor_save).setOnClickListener(v -> save());
    }
    private void save() {
        String name = ((EditText)findViewById(R.id.editor_name)).getText().toString().trim();
        String subject = ((EditText)findViewById(R.id.editor_subject)).getText().toString().trim();
        String description = ((EditText)findViewById(R.id.editor_description)).getText().toString().trim();
        String limitText = ((EditText)findViewById(R.id.editor_extra)).getText().toString().trim();
        if (Validation.isBlank(name) || Validation.isBlank(subject) || Validation.isBlank(description)) {
            Toast.makeText(this, "Name, subject and description are required", Toast.LENGTH_SHORT).show();
            return;
        }
        int limit;
        try { limit = Validation.isBlank(limitText) ? 10 : Integer.parseInt(limitText); }
        catch (NumberFormatException e) { Toast.makeText(this, "Member limit must be a number", Toast.LENGTH_SHORT).show(); return; }
        if (!Validation.validMemberLimit(limit)) {
            Toast.makeText(this, "Member limit must be between 2 and 50", Toast.LENGTH_SHORT).show();
            return;
        }
        boolean isPrivate = ((CheckBox)findViewById(R.id.editor_private)).isChecked();
        StudyGroup group = new StudyGroup(0, name, subject, description, isPrivate, limit, 1, 1);
        BrainBuddyRepository repository = new BrainBuddyRepository(this);
        repository.execute(() -> {
            long id = repository.insertGroup(group);
            runOnUiThread(() -> {
                if (id > 0) {
                    Toast.makeText(this, "Study group created", Toast.LENGTH_SHORT).show();
                    finish();
                } else Toast.makeText(this, "Could not save group", Toast.LENGTH_SHORT).show();
            });
        });
    }
}
