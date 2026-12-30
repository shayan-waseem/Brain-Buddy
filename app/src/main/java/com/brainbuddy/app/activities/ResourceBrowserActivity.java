package com.brainbuddy.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.brainbuddy.app.R;
import com.brainbuddy.app.models.ResourceItem;
import com.brainbuddy.app.repositories.BrainBuddyRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ResourceBrowserActivity extends AppCompatActivity {
    private RecyclerView list;
    private List<ResourceItem> all = new ArrayList<>();

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browser);
        ((TextView)findViewById(R.id.browser_title)).setText("Academic Resources");
        ((EditText)findViewById(R.id.browser_search)).setHint("Search resource title or subject");
        list = findViewById(R.id.browser_list);
        list.setLayoutManager(new LinearLayoutManager(this));
        findViewById(R.id.browser_add).setOnClickListener(v ->
                startActivity(new Intent(this, ResourceEditorActivity.class)));
        ((EditText)findViewById(R.id.browser_search)).addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s,int a,int b,int c) {}
            @Override public void afterTextChanged(Editable s) {}
            @Override public void onTextChanged(CharSequence s,int a,int b,int c) { filter(s.toString()); }
        });
        load();
    }
    @Override protected void onResume() { super.onResume(); if (list != null) load(); }
    private void load() {
        BrainBuddyRepository repository = new BrainBuddyRepository(this);
        repository.execute(() -> {
            all = repository.getResources();
            runOnUiThread(() -> filter(""));
        });
    }
    private void filter(String query) {
        String q = query.toLowerCase(Locale.US);
        List<ResourceItem> filtered = new ArrayList<>();
        for (ResourceItem r : all) if (r.getTitle().toLowerCase(Locale.US).contains(q)
                || r.getSubject().toLowerCase(Locale.US).contains(q)) filtered.add(r);
        list.setAdapter(new Adapter(filtered));
    }
    private static class Adapter extends RecyclerView.Adapter<Adapter.Holder> {
        final List<ResourceItem> items;
        Adapter(List<ResourceItem> items) { this.items = items; }
        @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup p,int v) {
            TextView text=(TextView) LayoutInflater.from(p.getContext()).inflate(R.layout.item_simple_card,p,false);
            return new Holder(text);
        }
        @Override public void onBindViewHolder(@NonNull Holder h,int i) {
            ResourceItem r=items.get(i);
            h.text.setText(r.getTitle()+"\n"+r.getSubject()+" • "+r.getType()
                    +" • "+r.getDescription());
            h.text.setOnClickListener(v -> Toast.makeText(v.getContext(),
                    r.getUri().isEmpty() ? "Local demo resource metadata" : "Opened document URI: "+r.getUri(),
                    Toast.LENGTH_SHORT).show());
        }
        @Override public int getItemCount() { return items.size(); }
        static class Holder extends RecyclerView.ViewHolder { TextView text; Holder(TextView v){super(v);text=v;} }
    }
}
