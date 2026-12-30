package com.brainbuddy.app.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.brainbuddy.app.R;
import com.brainbuddy.app.models.Discussion;
import com.brainbuddy.app.repositories.BrainBuddyRepository;
import com.brainbuddy.app.utils.Validation;

import java.util.List;

public class DiscussionDetailActivity extends AppCompatActivity {
    private int discussionId;
    private BrainBuddyRepository repository;
    private TextView title;
    private TextView subject;
    private TextView body;
    private LinearLayout repliesContainer;
    private EditText replyInput;
    private Button replyButton;
    private Button resolveButton;
    private boolean resolved;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_discussion_detail);
        discussionId = getIntent().getIntExtra("discussion_id", -1);
        if (discussionId < 1) {
            finish();
            return;
        }
        title = findViewById(R.id.discussion_title);
        subject = findViewById(R.id.discussion_subject);
        body = findViewById(R.id.discussion_body);
        repliesContainer = findViewById(R.id.replies_container);
        replyInput = findViewById(R.id.input_reply);
        replyButton = findViewById(R.id.button_reply);
        resolveButton = findViewById(R.id.button_resolve);
        repository = new BrainBuddyRepository(this);
        replyButton.setOnClickListener(v -> postReply());
        resolveButton.setOnClickListener(v -> toggleResolved());
    }

    @Override protected void onResume() {
        super.onResume();
        if (repository != null) loadDiscussion();
    }

    private void loadDiscussion() {
        repository.execute(() -> {
            Discussion discussion = repository.getDiscussion(discussionId);
            List<String> replies = repository.getReplies(discussionId);
            runOnUiThread(() -> {
                if (discussion == null) {
                    finish();
                    return;
                }
                title.setText(discussion.getTitle());
                subject.setText(discussion.getSubject() + " • " + discussion.getReplyCount() + " replies");
                body.setText(discussion.getBody());
                resolved = discussion.isResolved();
                resolveButton.setText(resolved ? "Reopen discussion" : "Mark as resolved");
                replyInput.setEnabled(!resolved);
                replyButton.setEnabled(!resolved);
                repliesContainer.removeAllViews();
                if (replies.isEmpty()) {
                    addReplyCard("No replies yet. Start the conversation.");
                } else {
                    for (int i = 0; i < replies.size(); i++) {
                        addReplyCard((i + 1) + ". " + replies.get(i));
                    }
                }
            });
        });
    }

    private void addReplyCard(String text) {
        TextView reply = new TextView(this);
        reply.setText(text);
        reply.setTextColor(getColor(R.color.text_primary));
        reply.setBackgroundResource(R.drawable.bg_card);
        int padding = (int) (14 * getResources().getDisplayMetrics().density);
        reply.setPadding(padding, padding, padding, padding);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.bottomMargin = padding;
        repliesContainer.addView(reply, params);
    }

    private void postReply() {
        String text = replyInput.getText().toString().trim();
        if (Validation.isBlank(text)) {
            replyInput.setError("Write a reply first");
            return;
        }
        replyButton.setEnabled(false);
        repository.execute(() -> {
            long result = repository.insertReply(discussionId, 1, text);
            runOnUiThread(() -> {
                if (result > 0) {
                    replyInput.setText("");
                    loadDiscussion();
                    Toast.makeText(this, "Reply saved", Toast.LENGTH_SHORT).show();
                } else {
                    replyButton.setEnabled(true);
                    Toast.makeText(this, "Could not save your reply", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void toggleResolved() {
        boolean newStatus = !resolved;
        resolveButton.setEnabled(false);
        repository.execute(() -> {
            int updated = repository.setDiscussionResolved(discussionId, newStatus);
            runOnUiThread(() -> {
                resolveButton.setEnabled(true);
                if (updated > 0) loadDiscussion();
                else Toast.makeText(this, "Could not update discussion", Toast.LENGTH_SHORT).show();
            });
        });
    }
}
