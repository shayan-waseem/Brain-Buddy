package com.brainbuddy.app.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.brainbuddy.app.R;
import com.brainbuddy.app.models.Student;
import com.brainbuddy.app.repositories.BrainBuddyRepository;
import com.brainbuddy.app.utils.MatchingScore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class DiscoverFragment extends Fragment {
    private final List<Student> students = new ArrayList<>();
    private final Set<Integer> requestedConnections = new HashSet<>();

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_discover, container, false);
        EditText search = root.findViewById(R.id.discover_search);
        Spinner subject = root.findViewById(R.id.discover_subject);
        subject.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item,
                Arrays.asList("All subjects", "Database Systems", "Data Structures and Algorithms",
                        "Object-Oriented Programming", "Artificial Intelligence")));
        RecyclerView list = root.findViewById(R.id.discover_list);
        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        final Student[] currentStudent = {null};
        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (currentStudent[0] != null) {
                    filter(list, s.toString(), subject.getSelectedItem().toString(), currentStudent[0]);
                }
            }
        });
        subject.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (currentStudent[0] != null) {
                    filter(list, search.getText().toString(), subject.getSelectedItem().toString(),
                            currentStudent[0]);
                }
            }

            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        BrainBuddyRepository repository = new BrainBuddyRepository(requireContext());
        repository.execute(() -> {
            Student current = repository.getStudent(1);
            List<Student> candidates = Arrays.asList(repository.getStudent(2), repository.getStudent(3),
                    repository.getStudent(4), repository.getStudent(5), repository.getStudent(6));
            Set<Integer> requestedConnections = new HashSet<>(repository.getConnectionRequests(1));
            if (getActivity() != null) getActivity().runOnUiThread(() -> {
                currentStudent[0] = current;
                students.clear();
                for (Student candidate : candidates) {
                    if (candidate != null) students.add(candidate);
                }
                this.requestedConnections.clear();
                this.requestedConnections.addAll(requestedConnections);
                if (current == null) {
                    Toast.makeText(requireContext(), "Your profile is unavailable", Toast.LENGTH_SHORT).show();
                    return;
                }
                filter(list, search.getText().toString(), subject.getSelectedItem().toString(), current);
            });
        });
        return root;
    }

    private void filter(RecyclerView list, String query, String selectedSubject, Student current) {
        List<Student> filtered = new ArrayList<>();
        String q = query.toLowerCase(Locale.US);
        for (Student s : students) {
            boolean matchesQuery = s.getName().toLowerCase(Locale.US).contains(q)
                    || s.getSubjects().toString().toLowerCase(Locale.US).contains(q);
            boolean matchesSubject = "All subjects".equals(selectedSubject)
                    || s.getSubjects().contains(selectedSubject);
            if (matchesQuery && matchesSubject) filtered.add(s);
        }
        list.setAdapter(new PartnerAdapter(filtered, current, requestedConnections));
    }

    private static class PartnerAdapter extends RecyclerView.Adapter<PartnerAdapter.Holder> {
        final List<Student> students;
        final Student current;
        final Set<Integer> requestedConnections;
        PartnerAdapter(List<Student> students, Student current, Set<Integer> requestedConnections) {
            this.students = students;
            this.current = current;
            this.requestedConnections = requestedConnections;
        }
        @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup p, int v) {
            TextView text = (TextView) LayoutInflater.from(p.getContext()).inflate(R.layout.item_simple_card, p, false);
            return new Holder(text);
        }
        @Override public void onBindViewHolder(@NonNull Holder h, int i) {
            Student s = students.get(i);
            int score = MatchingScore.calculate(current, s);
            h.text.setTag(s.getId());
            h.text.setText(s.getName() + "  " + score + "% match\n"
                    + s.getDegree() + " • Semester " + s.getSemester()
                    + "\nSubjects: " + String.join(", ", s.getSubjects())
                    + (requestedConnections.contains(s.getId())
                    ? "\nConnection request pending" : "\nTap to send a connection request"));
            h.text.setOnClickListener(v -> {
                if (requestedConnections.contains(s.getId())) {
                    Toast.makeText(v.getContext(), "Connection request already sent",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                BrainBuddyRepository repository = new BrainBuddyRepository(v.getContext());
                repository.execute(() -> {
                    long result = repository.requestConnection(current.getId(), s.getId(), s.getName());
                    v.post(() -> {
                        if (result > 0) requestedConnections.add(s.getId());
                        if (Integer.valueOf(s.getId()).equals(h.text.getTag())) {
                            int updatedScore = MatchingScore.calculate(current, s);
                            h.text.setText(s.getName() + "  " + updatedScore + "% match\n"
                                    + s.getDegree() + " • Semester " + s.getSemester()
                                    + "\nSubjects: " + String.join(", ", s.getSubjects())
                                    + (requestedConnections.contains(s.getId())
                                    ? "\nConnection request pending" : "\nTap to send a connection request"));
                        }
                        Toast.makeText(v.getContext(),
                                result > 0 ? "Connection request saved for " + s.getName()
                                        : "Connection request already sent",
                                Toast.LENGTH_SHORT).show();
                    });
                });
            });
        }
        @Override public int getItemCount() { return students.size(); }
        static class Holder extends RecyclerView.ViewHolder {
            TextView text;
            Holder(@NonNull TextView v) { super(v); text = v; }
        }
    }
}
