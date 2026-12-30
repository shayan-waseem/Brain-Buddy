package com.brainbuddy.app.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;
import com.brainbuddy.app.models.Student;
import com.brainbuddy.app.repositories.BrainBuddyRepository;
import com.brainbuddy.app.utils.Validation;

public class ProfileEditorActivity extends AppCompatActivity {
    private BrainBuddyRepository repository;
    private EditText name;
    private EditText degree;
    private EditText subjects;
    private EditText studyPreferences;
    private Button save;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editor);
        ((TextView)findViewById(R.id.editor_title)).setText("Edit student profile");
        name = findViewById(R.id.editor_name);
        degree = findViewById(R.id.editor_subject);
        subjects = findViewById(R.id.editor_description);
        studyPreferences = findViewById(R.id.editor_extra);
        name.setHint("Your name");
        degree.setHint("Degree program");
        subjects.setHint("Subjects, separated by commas");
        studyPreferences.setHint("Study mode • availability");
        findViewById(R.id.editor_private).setVisibility(android.view.View.GONE);
        save = findViewById(R.id.editor_save);
        save.setEnabled(false);
        save.setOnClickListener(v -> saveProfile());
        repository = new BrainBuddyRepository(this);
        repository.execute(() -> {
            Student student = repository.getStudent(1);
            runOnUiThread(() -> {
                if (student == null) {
                    Toast.makeText(this, "Could not load your profile", Toast.LENGTH_SHORT).show();
                    finish();
                    return;
                }
                name.setText(student.getName());
                degree.setText(student.getDegree());
                subjects.setText(String.join(", ", student.getSubjects()));
                studyPreferences.setText(student.getMode() + " • " + student.getAvailability());
                save.setEnabled(true);
            });
        });
    }

    private void saveProfile() {
        String displayName = name.getText().toString().trim();
        String degreeProgram = degree.getText().toString().trim();
        String subjectList = subjects.getText().toString().trim();
        String[] preferences = studyPreferences.getText().toString().split(" • ", 2);
        if (Validation.isBlank(displayName) || Validation.isBlank(degreeProgram)
                || Validation.isBlank(subjectList) || preferences.length != 2
                || Validation.isBlank(preferences[0]) || Validation.isBlank(preferences[1])) {
            Toast.makeText(this, "Complete each profile field. Separate mode and availability with •",
                    Toast.LENGTH_SHORT).show();
            return;
        }
        save.setEnabled(false);
        repository.execute(() -> {
            int updated = repository.updateStudentProfile(1, displayName, degreeProgram,
                    subjectList, preferences[0].trim(), preferences[1].trim());
            runOnUiThread(() -> {
                if (updated > 0) {
                    Toast.makeText(this, "Profile saved on this device", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    save.setEnabled(true);
                    Toast.makeText(this, "Could not save your profile", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}
