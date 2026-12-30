package com.brainbuddy.app.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.brainbuddy.app.R;
import com.brainbuddy.app.activities.GroupEditorActivity;
import com.brainbuddy.app.activities.ResourceBrowserActivity;
import com.brainbuddy.app.activities.DiscussionBrowserActivity;
import com.brainbuddy.app.activities.SessionEditorActivity;
import com.brainbuddy.app.repositories.BrainBuddyRepository;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HomeFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_home, container, false);
        TextView date = root.findViewById(R.id.text_date);
        date.setText(new SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(new Date()));
        root.findViewById(R.id.button_create_group).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), GroupEditorActivity.class)));
        root.findViewById(R.id.button_schedule).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), SessionEditorActivity.class)));
        root.findViewById(R.id.button_resources).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), ResourceBrowserActivity.class)));
        root.findViewById(R.id.button_discussions).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), DiscussionBrowserActivity.class)));
        RecyclerView list = root.findViewById(R.id.home_list);
        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        BrainBuddyRepository repository = new BrainBuddyRepository(requireContext());
        repository.execute(() -> {
            List<String> items = new ArrayList<>();
            items.add("Database Systems — SQL Joins\nToday, 4:00 PM • Online");
            for (var group : repository.getGroups()) {
                items.add(group.getName() + "\n" + group.getSubject() + " • " + group.getMemberCount() + " members");
            }
            items.add("SQL Joins Cheat Sheet\nDatabase Systems • Local PDF");
            if (getActivity() != null) getActivity().runOnUiThread(() ->
                    list.setAdapter(new StringAdapter(items)));
        });
        return root;
    }

    private static class StringAdapter extends RecyclerView.Adapter<StringAdapter.Holder> {
        private final List<String> items;
        StringAdapter(List<String> items) { this.items = items; }
        @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup p, int v) {
            TextView text = (TextView) LayoutInflater.from(p.getContext()).inflate(
                    R.layout.item_simple_card, p, false);
            return new Holder(text);
        }
        @Override public void onBindViewHolder(@NonNull Holder h, int i) { h.text.setText(items.get(i)); }
        @Override public int getItemCount() { return items.size(); }
        static class Holder extends RecyclerView.ViewHolder {
            TextView text;
            Holder(@NonNull TextView itemView) { super(itemView); text = itemView; }
        }
    }
}
