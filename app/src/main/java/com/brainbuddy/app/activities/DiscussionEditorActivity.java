package com.brainbuddy.app.activities;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;
import com.brainbuddy.app.models.Discussion;
import com.brainbuddy.app.repositories.BrainBuddyRepository;
import com.brainbuddy.app.utils.Validation;

public class DiscussionEditorActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editor);
        ((TextView)findViewById(R.id.editor_title)).setText("New discussion");
        ((EditText)findViewById(R.id.editor_name)).setHint("Question title");
        ((EditText)findViewById(R.id.editor_subject)).setHint("Subject");
        ((EditText)findViewById(R.id.editor_description)).setHint("Describe your question");
        findViewById(R.id.editor_extra).setVisibility(android.view.View.GONE);
        findViewById(R.id.editor_private).setVisibility(android.view.View.GONE);
        findViewById(R.id.editor_save).setOnClickListener(v -> save());
    }
    private void save() {
        String title = ((EditText)findViewById(R.id.editor_name)).getText().toString().trim();
        String subject = ((EditText)findViewById(R.id.editor_subject)).getText().toString().trim();
        String body = ((EditText)findViewById(R.id.editor_description)).getText().toString().trim();
        if (Validation.isBlank(title) || Validation.isBlank(subject) || Validation.isBlank(body)) {
            Toast.makeText(this, "All discussion fields are required", Toast.LENGTH_SHORT).show();
            return;
        }
        Discussion discussion = new Discussion(0, subject, title, body, 1, false, 0);
        discussion.setGroupId(getIntent().getIntExtra("group_id", 0));
        BrainBuddyRepository repository = new BrainBuddyRepository(this);
        repository.execute(() -> {
            long id = repository.insertDiscussion(discussion);
            runOnUiThread(() -> {
                if (id > 0) { Toast.makeText(this, "Discussion posted", Toast.LENGTH_SHORT).show(); finish(); }
                else Toast.makeText(this, "Could not post discussion", Toast.LENGTH_SHORT).show();
            });
        });
    }
}
