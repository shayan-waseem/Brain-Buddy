package com.brainbuddy.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.brainbuddy.app.R;
import com.brainbuddy.app.models.Discussion;
import com.brainbuddy.app.repositories.BrainBuddyRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DiscussionBrowserActivity extends AppCompatActivity {
    private RecyclerView list;
    private List<Discussion> all = new ArrayList<>();
    private int groupId;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browser);
        ((TextView)findViewById(R.id.browser_title)).setText("Academic Discussions");
        groupId = getIntent().getIntExtra("group_id", 0);
        if (groupId > 0) ((TextView)findViewById(R.id.browser_title)).setText("Group Discussions");
        ((EditText)findViewById(R.id.browser_search)).setHint("Search questions or subjects");
        list=findViewById(R.id.browser_list);
        list.setLayoutManager(new LinearLayoutManager(this));
        findViewById(R.id.browser_add).setOnClickListener(v -> {
            Intent intent = new Intent(this, DiscussionEditorActivity.class);
            intent.putExtra("group_id", groupId);
            startActivity(intent);
        });
        ((EditText)findViewById(R.id.browser_search)).addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s,int a,int b,int c) {}
            @Override public void afterTextChanged(Editable s) {}
            @Override public void onTextChanged(CharSequence s,int a,int b,int c) { filter(s.toString()); }
        });
    }
    @Override protected void onResume() { super.onResume(); if (list != null) load(); }
    private void load() {
        BrainBuddyRepository repository=new BrainBuddyRepository(this);
        repository.execute(() -> {
            all = repository.getDiscussions(groupId);
            runOnUiThread(() -> filter(((EditText)findViewById(R.id.browser_search))
                    .getText().toString()));
        });
    }
    private void filter(String query) {
        String q=query.toLowerCase(Locale.US);
        List<Discussion> filtered=new ArrayList<>();
        for(Discussion d:all) if(d.getTitle().toLowerCase(Locale.US).contains(q)
                || d.getSubject().toLowerCase(Locale.US).contains(q)) filtered.add(d);
        list.setAdapter(new Adapter(filtered));
    }
    private static class Adapter extends RecyclerView.Adapter<Adapter.Holder> {
        final List<Discussion> items;
        Adapter(List<Discussion> items){this.items=items;}
        @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup p,int v) {
            TextView text=(TextView) LayoutInflater.from(p.getContext()).inflate(R.layout.item_simple_card,p,false);
            return new Holder(text);
        }
        @Override public void onBindViewHolder(@NonNull Holder h,int i) {
            Discussion d=items.get(i);
            h.text.setText(d.getTitle()+"\n"+d.getSubject()+" • "+d.getReplyCount()+" replies"
                    +(d.isResolved()?" • Resolved":""));
            h.text.setOnClickListener(v -> {
                Intent intent = new Intent(v.getContext(), DiscussionDetailActivity.class);
                intent.putExtra("discussion_id", d.getId());
                v.getContext().startActivity(intent);
            });
        }
        @Override public int getItemCount(){return items.size();}
        static class Holder extends RecyclerView.ViewHolder { TextView text; Holder(TextView v){super(v);text=v;} }
    }
}
