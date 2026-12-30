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
import com.brainbuddy.app.models.Student;
import com.brainbuddy.app.repositories.BrainBuddyRepository;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HomeFragment extends Fragment {
    private RecyclerView list;
    private TextView greeting;
    private BrainBuddyRepository repository;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_home, container, false);
        TextView date = root.findViewById(R.id.text_date);
        date.setText(new SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(new Date()));
        greeting = root.findViewById(R.id.text_home_welcome);
        root.findViewById(R.id.button_create_group).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), GroupEditorActivity.class)));
        root.findViewById(R.id.button_schedule).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), SessionEditorActivity.class)));
        root.findViewById(R.id.button_resources).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), ResourceBrowserActivity.class)));
        root.findViewById(R.id.button_discussions).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), DiscussionBrowserActivity.class)));
        list = root.findViewById(R.id.home_list);
        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        repository = new BrainBuddyRepository(requireContext());
        return root;
    }

    @Override public void onResume() {
        super.onResume();
        if (repository != null) loadHome();
    }

    private void loadHome() {
        boolean guestMode = requireContext().getSharedPreferences("brain_buddy", 0)
                .getBoolean("guest_mode", false);
        repository.execute(() -> {
            List<String> items = new ArrayList<>();
            Student student = repository.getStudent(1);
            List<com.brainbuddy.app.models.StudySession> sessions = repository.getSessions();
            for (var session : sessions) {
                items.add(session.getSubject() + " — " + session.getTopic() + "\n"
                        + session.getDateTime() + " • " + session.getMode());
            }
            for (var group : repository.getGroups()) {
                items.add(group.getName() + "\n" + group.getSubject() + " • " + group.getMemberCount() + " members");
            }
            for (var resource : repository.getResources()) {
                items.add(resource.getTitle() + "\n" + resource.getSubject() + " • " + resource.getType());
            }
            if (items.isEmpty()) items.add("Nothing here yet. Create a group or schedule a session to get started.");
            if (getActivity() != null) getActivity().runOnUiThread(() -> {
                if (guestMode) {
                    greeting.setText(getGreeting() + ", Guest");
                } else if (student != null) {
                    String firstName = student.getName().split("\\s+", 2)[0];
                    greeting.setText(getGreeting() + ", " + firstName);
                }
                list.setAdapter(new StringAdapter(items));
            });
        });
    }

    private String getGreeting() {
        int hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY);
        if (hour < 12) return "Good morning";
        if (hour < 17) return "Good afternoon";
        return "Good evening";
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
