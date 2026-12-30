package com.brainbuddy.app.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.brainbuddy.app.R;
import com.brainbuddy.app.activities.GroupDetailActivity;
import com.brainbuddy.app.activities.GroupEditorActivity;
import com.brainbuddy.app.models.StudyGroup;
import com.brainbuddy.app.repositories.BrainBuddyRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GroupsFragment extends Fragment {
    private RecyclerView recycler;
    private EditText search;
    private List<StudyGroup> all = new ArrayList<>();
    private BrainBuddyRepository repository;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_groups, container, false);
        recycler = root.findViewById(R.id.groups_list);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        search = root.findViewById(R.id.input_groups_search);
        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void afterTextChanged(Editable s) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) { filter(s.toString()); }
        });
        root.findViewById(R.id.button_add_group).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), GroupEditorActivity.class)));
        repository = new BrainBuddyRepository(requireContext());
        return root;
    }

    @Override public void onResume() { super.onResume(); if (repository != null) load(); }

    private void load() {
        repository.execute(() -> {
            all = repository.getGroups();
            if (getActivity() != null) getActivity().runOnUiThread(() ->
                    filter(search.getText().toString()));
        });
    }

    private void filter(String query) {
        String q = query.toLowerCase(Locale.US);
        List<StudyGroup> filtered = new ArrayList<>();
        for (StudyGroup group : all) {
            if (group.getName().toLowerCase(Locale.US).contains(q)
                    || group.getSubject().toLowerCase(Locale.US).contains(q)) filtered.add(group);
        }
        recycler.setAdapter(new Adapter(filtered));
    }

    private static class Adapter extends RecyclerView.Adapter<Adapter.Holder> {
        final List<StudyGroup> items;
        Adapter(List<StudyGroup> items) { this.items = items; }
        @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup p, int v) {
            TextView text = (TextView) LayoutInflater.from(p.getContext()).inflate(R.layout.item_simple_card, p, false);
            return new Holder(text);
        }
        @Override public void onBindViewHolder(@NonNull Holder h, int i) {
            StudyGroup g = items.get(i);
            h.text.setText(g.getName() + "\n" + g.getSubject() + " • " +
                    g.getMemberCount() + "/" + g.getMaxMembers() + " members");
            h.text.setOnClickListener(v -> {
                Intent intent = new Intent(v.getContext(), GroupDetailActivity.class);
                intent.putExtra("group_id", g.getId());
                v.getContext().startActivity(intent);
            });
        }
        @Override public int getItemCount() { return items.size(); }
        static class Holder extends RecyclerView.ViewHolder {
            TextView text;
            Holder(@NonNull TextView v) { super(v); text = v; }
        }
    }
}
