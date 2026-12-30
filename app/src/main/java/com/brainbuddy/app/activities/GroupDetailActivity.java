package com.brainbuddy.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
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
            String membershipStatus = repository.getMembershipStatus(groupId, 1);
            runOnUiThread(() -> {
                if (finalSelected == null) { finish(); return; }
                ((TextView)findViewById(R.id.detail_title)).setText(finalSelected.getName());
                ((TextView)findViewById(R.id.detail_subject)).setText(finalSelected.getSubject()
                        + " • " + finalSelected.getMemberCount() + "/" + finalSelected.getMaxMembers() + " members");
                ((TextView)findViewById(R.id.detail_body)).setText(finalSelected.getDescription()
                        + "\n\nVisibility: " + (finalSelected.isPrivate() ? "Private" : "Public"));
                Button action = findViewById(R.id.detail_action);
                if (finalSelected.getOwnerId() == 1) {
                    action.setText("You own this group");
                    action.setEnabled(false);
                } else if ("joined".equals(membershipStatus)) {
                    action.setText("Joined");
                    action.setEnabled(false);
                } else if ("pending".equals(membershipStatus)) {
                    action.setText("Request pending");
                    action.setEnabled(false);
                }
            });
        });
        findViewById(R.id.detail_action).setOnClickListener(v ->
                repository.execute(() -> {
                    long result = repository.joinGroup(groupId, 1);
                    String status = repository.getMembershipStatus(groupId, 1);
                    runOnUiThread(() -> {
                        Button action = findViewById(R.id.detail_action);
                        if ("joined".equals(status)) {
                            action.setText("Joined");
                            action.setEnabled(false);
                        } else if ("pending".equals(status)) {
                            action.setText("Request pending");
                            action.setEnabled(false);
                        }
                        String message = result == -1 ? "You already joined or requested access"
                                : result == -2 ? "This group is full or no longer available"
                                : "Group access saved";
                        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
                    });
                }));
        findViewById(R.id.detail_resources).setOnClickListener(v -> {
            Intent intent = new Intent(this, ResourceBrowserActivity.class);
            intent.putExtra("group_id", groupId);
            startActivity(intent);
        });
        findViewById(R.id.detail_discussion).setOnClickListener(v -> {
            Intent intent = new Intent(this, DiscussionBrowserActivity.class);
            intent.putExtra("group_id", groupId);
            startActivity(intent);
        });
    }
}
