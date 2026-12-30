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
import com.brainbuddy.app.activities.SessionEditorActivity;
import com.brainbuddy.app.models.StudySession;
import com.brainbuddy.app.repositories.BrainBuddyRepository;

import java.util.List;

public class ScheduleFragment extends Fragment {
    private RecyclerView list;
    private BrainBuddyRepository repository;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_schedule, container, false);
        list = root.findViewById(R.id.schedule_list);
        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        root.findViewById(R.id.button_add_session).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), SessionEditorActivity.class)));
        repository = new BrainBuddyRepository(requireContext());
        return root;
    }

    @Override public void onResume() {
        super.onResume();
        if (repository != null) loadSessions();
    }

    private void loadSessions() {
        repository.execute(() -> {
            List<StudySession> sessions = repository.getSessions();
            if (getActivity() != null) getActivity().runOnUiThread(() ->
                    list.setAdapter(new Adapter(sessions)));
        });
    }

    private static class Adapter extends RecyclerView.Adapter<Adapter.Holder> {
        final List<StudySession> items;
        Adapter(List<StudySession> items) { this.items = items; }
        @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup p, int v) {
            TextView text = (TextView) LayoutInflater.from(p.getContext()).inflate(R.layout.item_simple_card, p, false);
            return new Holder(text);
        }
        @Override public void onBindViewHolder(@NonNull Holder h, int i) {
            StudySession s = items.get(i);
            h.text.setText(s.getSubject() + "\n" + s.getTopic() + "\n"
                    + s.getDateTime() + " • " + s.getMode());
        }
        @Override public int getItemCount() { return items.size(); }
        static class Holder extends RecyclerView.ViewHolder { TextView text; Holder(TextView v) { super(v); text=v; } }
    }
}
