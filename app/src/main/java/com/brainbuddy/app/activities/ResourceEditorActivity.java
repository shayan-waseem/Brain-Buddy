package com.brainbuddy.app.activities;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;
import com.brainbuddy.app.models.ResourceItem;
import com.brainbuddy.app.repositories.BrainBuddyRepository;
import com.brainbuddy.app.utils.Validation;

public class ResourceEditorActivity extends AppCompatActivity {
    private Uri selectedUri;
    private final ActivityResultLauncher<Intent> filePicker =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    selectedUri = result.getData().getData();
                    if (selectedUri != null) {
                        getContentResolver().takePersistableUriPermission(selectedUri,
                                Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        ((TextView)findViewById(R.id.editor_extra)).setText(selectedUri.toString());
                        Toast.makeText(this, "Document selected", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editor);
        ((TextView)findViewById(R.id.editor_title)).setText("Add academic resource");
        ((EditText)findViewById(R.id.editor_name)).setHint("Resource title");
        ((EditText)findViewById(R.id.editor_subject)).setHint("Subject");
        ((EditText)findViewById(R.id.editor_description)).setHint("Description");
        ((EditText)findViewById(R.id.editor_extra)).setHint("Tap Save to choose a local document");
        findViewById(R.id.editor_private).setVisibility(android.view.View.GONE);
        ((Button)findViewById(R.id.editor_save)).setText("Choose document & save");
        findViewById(R.id.editor_save).setOnClickListener(v -> openPicker());
    }

    private void openPicker() {
        String title = ((EditText)findViewById(R.id.editor_name)).getText().toString().trim();
        String subject = ((EditText)findViewById(R.id.editor_subject)).getText().toString().trim();
        String description = ((EditText)findViewById(R.id.editor_description)).getText().toString().trim();
        if (Validation.isBlank(title) || Validation.isBlank(subject) || Validation.isBlank(description)) {
            Toast.makeText(this, "Title, subject and description are required", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        intent.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{"application/pdf", "application/msword",
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                "application/vnd.ms-powerpoint", "application/vnd.ms-excel", "text/plain"});
        filePicker.launch(intent);
    }

    @Override protected void onStop() {
        super.onStop();
        if (selectedUri == null) return;
        saveResource();
    }

    private void saveResource() {
        String title = ((EditText)findViewById(R.id.editor_name)).getText().toString().trim();
        String subject = ((EditText)findViewById(R.id.editor_subject)).getText().toString().trim();
        String description = ((EditText)findViewById(R.id.editor_description)).getText().toString().trim();
        if (Validation.isBlank(title) || Validation.isBlank(subject) || Validation.isBlank(description)) return;
        ResourceItem item = new ResourceItem(0, title, subject, "Local document",
                description, selectedUri.toString(), 1);
        selectedUri = null;
        BrainBuddyRepository repository = new BrainBuddyRepository(this);
        repository.execute(() -> {
            repository.insertResource(item);
            runOnUiThread(() -> { Toast.makeText(this, "Local resource saved", Toast.LENGTH_SHORT).show(); finish(); });
        });
    }
}
