package com.brainbuddy.app.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import java.util.List;
import java.util.Locale;

public class DiscoverFragment extends Fragment {
    private final List<Student> students = new ArrayList<>();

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

        BrainBuddyRepository repository = new BrainBuddyRepository(requireContext());
        repository.execute(() -> {
            Student current = repository.getStudent(1);
            students.clear();
            students.addAll(Arrays.asList(repository.getStudent(2), repository.getStudent(3),
                    repository.getStudent(4)));
            if (getActivity() != null) getActivity().runOnUiThread(() -> {
                list.setAdapter(new PartnerAdapter(students, current));
                search.addTextChangedListener(new TextWatcher() {
                    @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
                    @Override public void afterTextChanged(Editable s) {}
                    @Override public void onTextChanged(CharSequence s, int a, int b, int c) {
                        filter(list, s.toString(), current);
                    }
                });
            });
        });
        return root;
    }

    private void filter(RecyclerView list, String query, Student current) {
        List<Student> filtered = new ArrayList<>();
        String q = query.toLowerCase(Locale.US);
        for (Student s : students) {
            if (s.getName().toLowerCase(Locale.US).contains(q)
                    || s.getSubjects().toString().toLowerCase(Locale.US).contains(q)) filtered.add(s);
        }
        list.setAdapter(new PartnerAdapter(filtered, current));
    }

    private static class PartnerAdapter extends RecyclerView.Adapter<PartnerAdapter.Holder> {
        final List<Student> students;
        final Student current;
        PartnerAdapter(List<Student> students, Student current) { this.students = students; this.current = current; }
        @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup p, int v) {
            TextView text = (TextView) LayoutInflater.from(p.getContext()).inflate(R.layout.item_simple_card, p, false);
            return new Holder(text);
        }
        @Override public void onBindViewHolder(@NonNull Holder h, int i) {
            Student s = students.get(i);
            int score = MatchingScore.calculate(current, s);
            h.text.setText(s.getName() + "  " + score + "% match\n"
                    + s.getDegree() + " • Semester " + s.getSemester()
                    + "\nSubjects: " + String.join(", ", s.getSubjects()));
            h.text.setOnClickListener(v -> Toast.makeText(v.getContext(),
                    "Connection request sent to " + s.getName(), Toast.LENGTH_SHORT).show());
        }
        @Override public int getItemCount() { return students.size(); }
        static class Holder extends RecyclerView.ViewHolder {
            TextView text;
            Holder(@NonNull TextView v) { super(v); text = v; }
        }
    }
}
