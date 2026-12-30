package com.brainbuddy.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;
import com.brainbuddy.app.models.StudyGroup;
import com.brainbuddy.app.repositories.BrainBuddyRepository;

import java.util.List;

public class GroupDetailActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        int groupId = getIntent().getIntExtra("group_id", -1);
        BrainBuddyRepository repository = new BrainBuddyRepository(this);
        repository.execute(() -> {
            StudyGroup selected = null;
            List<StudyGroup> groups = repository.getGroups();
            for (StudyGroup g : groups) if (g.getId() == groupId) selected = g;
            StudyGroup finalSelected = selected;
            runOnUiThread(() -> {
                if (finalSelected == null) { finish(); return; }
                ((TextView)findViewById(R.id.detail_title)).setText(finalSelected.getName());
                ((TextView)findViewById(R.id.detail_subject)).setText(finalSelected.getSubject()
                        + " • " + finalSelected.getMemberCount() + "/" + finalSelected.getMaxMembers() + " members");
                ((TextView)findViewById(R.id.detail_body)).setText(finalSelected.getDescription()
                        + "\n\nVisibility: " + (finalSelected.isPrivate() ? "Private" : "Public")
                        + "\nMembers: demo list includes Shayan, Areeba, Hamza and Zara.");
            });
        });
        findViewById(R.id.detail_action).setOnClickListener(v ->
                repository.execute(() -> {
                    long result = repository.joinGroup(groupId, 1);
                    runOnUiThread(() -> Toast.makeText(this,
                            result > 0 ? "Join request sent" : "You already requested to join",
                            Toast.LENGTH_SHORT).show());
                }));
        findViewById(R.id.detail_resources).setOnClickListener(v ->
                startActivity(new Intent(this, ResourceEditorActivity.class)));
        findViewById(R.id.detail_discussion).setOnClickListener(v ->
                startActivity(new Intent(this, DiscussionEditorActivity.class)));
    }
}
