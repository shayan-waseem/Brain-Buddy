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

import java.util.Locale;

public class ProfileFragment extends Fragment {
    private TextView name;
    private TextView avatar;
    private TextView details;
    private BrainBuddyRepository repository;
    private boolean guestMode;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_profile, container, false);
        name = root.findViewById(R.id.profile_name);
        avatar = root.findViewById(R.id.profile_avatar);
        details = root.findViewById(R.id.profile_details);
        TextView logout = root.findViewById(R.id.button_logout);
        guestMode = requireContext().getSharedPreferences("brain_buddy", 0)
                .getBoolean("guest_mode", false);
        logout.setText(guestMode ? "Exit guest mode" : "Log out");
        root.findViewById(R.id.button_edit_profile)
                .setVisibility(guestMode ? View.GONE : View.VISIBLE);
        repository = new BrainBuddyRepository(requireContext());
        root.findViewById(R.id.button_edit_profile).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), ProfileEditorActivity.class)));
        root.findViewById(R.id.button_notifications).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), NotificationActivity.class)));
        root.findViewById(R.id.button_lab).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), LabActivity.class)));
        root.findViewById(R.id.button_logout).setOnClickListener(v -> {
            requireContext().getSharedPreferences("brain_buddy", 0).edit()
                    .putBoolean("logged_in", false)
                    .putBoolean("guest_mode", false).apply();
            Intent intent = new Intent(requireContext(), AuthActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
        return root;
    }

    @Override public void onResume() {
        super.onResume();
        if (guestMode) {
            name.setText("Guest");
            details.setText("Browsing as a guest\nYour profile is not linked.");
            avatar.setText("G");
            return;
        }
        if (repository == null) return;
        repository.execute(() -> {
            var student = repository.getStudent(1);
            if (getActivity() != null) getActivity().runOnUiThread(() -> {
                if (student == null) {
                    name.setText("Profile unavailable");
                    details.setText("");
                    avatar.setText("?");
                    return;
                }
                name.setText(student.getName());
                details.setText(student.getDegree() + "\nSemester " + student.getSemester()
                        + "\n" + String.join(", ", student.getSubjects()));
                String fullName = student.getName().trim();
                String initials = "?";
                if (!fullName.isEmpty()) {
                    String[] parts = fullName.split("\\s+");
                    initials = parts[0].substring(0, 1);
                    if (parts.length > 1) initials += parts[parts.length - 1].substring(0, 1);
                }
                avatar.setText(initials.toUpperCase(Locale.getDefault()));
            });
        });
    }
}
