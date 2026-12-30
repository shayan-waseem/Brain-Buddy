package com.brainbuddy.app.activities;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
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
    private static final String TAG = "ResourceEditor";
    private Uri selectedUri;
    private int groupId;
    private Button saveButton;
    private TextView fileDescription;
    private final ActivityResultLauncher<Intent> filePicker =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    int flags = result.getData().getFlags();
                    int readPermission = flags & Intent.FLAG_GRANT_READ_URI_PERMISSION;
                    if (uri == null || readPermission == 0
                            || (flags & Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION) == 0) {
                        Toast.makeText(this, "Choose a document that can be saved on this device",
                                Toast.LENGTH_LONG).show();
                        return;
                    }
                    try {
                        getContentResolver().takePersistableUriPermission(uri, readPermission);
                    } catch (SecurityException exception) {
                        Toast.makeText(this, "Could not keep access to that document",
                                Toast.LENGTH_LONG).show();
                        return;
                    }
                    selectedUri = uri;
                    fileDescription.setText("Document selected. Tap Save resource to finish.");
                    saveButton.setText("Save resource");
                }
            });

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editor);
        groupId = getIntent().getIntExtra("group_id", 0);
        if (savedInstanceState != null && savedInstanceState.containsKey("selected_uri")) {
            selectedUri = Uri.parse(savedInstanceState.getString("selected_uri"));
        }
        ((TextView)findViewById(R.id.editor_title)).setText("Add academic resource");
        ((EditText)findViewById(R.id.editor_name)).setHint("Resource title");
        ((EditText)findViewById(R.id.editor_subject)).setHint("Subject");
        ((EditText)findViewById(R.id.editor_description)).setHint("Description");
        fileDescription = findViewById(R.id.editor_extra);
        fileDescription.setHint("Choose a local document");
        findViewById(R.id.editor_private).setVisibility(android.view.View.GONE);
        saveButton = findViewById(R.id.editor_save);
        saveButton.setText("Choose document");
        if (selectedUri != null) {
            fileDescription.setText("Document selected. Tap Save resource to finish.");
            saveButton.setText("Save resource");
        }
        saveButton.setOnClickListener(v -> {
            if (selectedUri == null) openPicker();
            else saveResource();
        });
    }

    @Override protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (selectedUri != null) outState.putString("selected_uri", selectedUri.toString());
    }

    @Override protected void onDestroy() {
        if (selectedUri != null && !isChangingConfigurations()) {
            try {
                getContentResolver().releasePersistableUriPermission(
                        selectedUri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
            } catch (SecurityException exception) {
                Log.w(TAG, "Could not release unused document permission", exception);
            }
        }
        super.onDestroy();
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

    private void saveResource() {
        String title = ((EditText)findViewById(R.id.editor_name)).getText().toString().trim();
        String subject = ((EditText)findViewById(R.id.editor_subject)).getText().toString().trim();
        String description = ((EditText)findViewById(R.id.editor_description)).getText().toString().trim();
        if (Validation.isBlank(title) || Validation.isBlank(subject) || Validation.isBlank(description)) {
            Toast.makeText(this, "Title, subject and description are required", Toast.LENGTH_SHORT).show();
            return;
        }
        if (selectedUri == null) {
            Toast.makeText(this, "Choose a local document first", Toast.LENGTH_SHORT).show();
            return;
        }
        ResourceItem item = new ResourceItem(0, title, subject, "Local document",
                description, selectedUri.toString(), 1);
        item.setGroupId(groupId);
        saveButton.setEnabled(false);
        BrainBuddyRepository repository = new BrainBuddyRepository(this);
        repository.execute(() -> {
            long id = repository.insertResource(item);
            runOnUiThread(() -> {
                if (id > 0) {
                    selectedUri = null;
                    Toast.makeText(this, "Local resource saved", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    saveButton.setEnabled(true);
                    Toast.makeText(this, "Could not save this resource", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}
