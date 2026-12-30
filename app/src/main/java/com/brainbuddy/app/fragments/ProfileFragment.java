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

import com.brainbuddy.app.R;
import com.brainbuddy.app.activities.AuthActivity;
import com.brainbuddy.app.activities.LabActivity;
import com.brainbuddy.app.activities.ProfileEditorActivity;
import com.brainbuddy.app.activities.NotificationActivity;
import com.brainbuddy.app.repositories.BrainBuddyRepository;

public class ProfileFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_profile, container, false);
        TextView name = root.findViewById(R.id.profile_name);
        TextView details = root.findViewById(R.id.profile_details);
        BrainBuddyRepository repository = new BrainBuddyRepository(requireContext());
        repository.execute(() -> {
            var student = repository.getStudent(1);
            if (getActivity() != null) getActivity().runOnUiThread(() -> {
                name.setText(student.getName());
                details.setText(student.getDegree() + "\nSemester " + student.getSemester()
                        + "\n" + String.join(", ", student.getSubjects()));
            });
        });
        root.findViewById(R.id.button_edit_profile).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), ProfileEditorActivity.class)));
        root.findViewById(R.id.button_notifications).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), NotificationActivity.class)));
        root.findViewById(R.id.button_lab).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), LabActivity.class)));
        root.findViewById(R.id.button_logout).setOnClickListener(v -> {
            requireContext().getSharedPreferences("brain_buddy", 0).edit()
                    .putBoolean("logged_in", false).apply();
            Intent intent = new Intent(requireContext(), AuthActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
        return root;
    }
}
