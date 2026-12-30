package com.brainbuddy.app.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.brainbuddy.app.R;
import com.brainbuddy.app.fragments.DiscoverFragment;
import com.brainbuddy.app.fragments.GroupsFragment;
import com.brainbuddy.app.fragments.HomeFragment;
import com.brainbuddy.app.fragments.ProfileFragment;
import com.brainbuddy.app.fragments.ScheduleFragment;
import com.brainbuddy.app.repositories.BrainBuddyRepository;
import com.brainbuddy.app.utils.Validation;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView nav = findViewById(R.id.bottom_navigation);
        nav.setOnItemSelectedListener(item -> {
            Fragment fragment;
            int id = item.getItemId();
            if (id == R.id.nav_discover) fragment = new DiscoverFragment();
            else if (id == R.id.nav_groups) fragment = new GroupsFragment();
            else if (id == R.id.nav_schedule) fragment = new ScheduleFragment();
            else if (id == R.id.nav_profile) fragment = new ProfileFragment();
            else fragment = new HomeFragment();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment).commit();
            return true;
        });
        if (savedInstanceState == null) nav.setSelectedItemId(R.id.nav_home);
        getWindow().getDecorView().post(this::showCompleteProfilePrompt);
    }

    private void showCompleteProfilePrompt() {
        android.content.SharedPreferences preferences =
                getSharedPreferences("brain_buddy", MODE_PRIVATE);
        if (!preferences.getBoolean("logged_in", false)
                || preferences.getBoolean("guest_mode", false)
                || preferences.getBoolean("profile_complete", false)) {
            return;
        }
        new AlertDialog.Builder(this)
                .setTitle("Complete your profile")
                .setNegativeButton("Skip for now", (dialog, which) -> { })
                .setPositiveButton("Complete profile", (dialog, which) -> showProfileForm())
                .setCancelable(false)
                .show();
    }

    private void showProfileForm() {
        View form = getLayoutInflater().inflate(R.layout.dialog_complete_profile, null);
        EditText profileName = form.findViewById(R.id.completion_name);
        EditText university = form.findViewById(R.id.completion_university);
        EditText degree = form.findViewById(R.id.completion_degree);
        EditText semester = form.findViewById(R.id.completion_semester);
        EditText subjects = form.findViewById(R.id.completion_subjects);
        EditText interests = form.findViewById(R.id.completion_interests);
        Spinner mode = form.findViewById(R.id.completion_mode);
        EditText availability = form.findViewById(R.id.completion_availability);
        EditText bio = form.findViewById(R.id.completion_bio);
        ArrayAdapter<String> modeAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                Arrays.asList("Choose study mode", "Both", "Online", "In-person"));
        modeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        mode.setAdapter(modeAdapter);
        mode.setSelection(0);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Complete your profile")
                .setView(form)
                .setNegativeButton("Back", null)
                .setPositiveButton("Save profile", null)
                .create();
        dialog.setCancelable(false);

        BrainBuddyRepository repository = new BrainBuddyRepository(this);
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setOnClickListener(v -> {
            dialog.dismiss();
            showCompleteProfilePrompt();
        });
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            profileName.setError(null);
            university.setError(null);
            degree.setError(null);
            semester.setError(null);
            subjects.setError(null);
            interests.setError(null);
            availability.setError(null);
            String nameValue = profileName.getText().toString().trim();
            String universityValue = university.getText().toString().trim();
            String degreeValue = degree.getText().toString().trim();
            String semesterValue = semester.getText().toString().trim();
            String subjectsValue = subjects.getText().toString().trim();
            String interestsValue = interests.getText().toString().trim();
            String availabilityValue = availability.getText().toString().trim();
            String bioValue = bio.getText().toString().trim();
            String modeValue = mode.getSelectedItem().toString();
            int semesterNumber;
            try {
                semesterNumber = Integer.parseInt(semesterValue);
            } catch (NumberFormatException exception) {
                semester.setError("Enter a semester from 1 to 12");
                return;
            }
            if (Validation.isBlank(nameValue) || Validation.isBlank(universityValue)
                    || Validation.isBlank(degreeValue) || Validation.isBlank(subjectsValue)
                    || Validation.isBlank(interestsValue) || Validation.isBlank(availabilityValue)
                    || mode.getSelectedItemPosition() == 0
                    || semesterNumber < 1 || semesterNumber > 12) {
                if (Validation.isBlank(nameValue)) profileName.setError("Enter your name");
                if (Validation.isBlank(universityValue)) university.setError("Enter your university");
                if (Validation.isBlank(degreeValue)) degree.setError("Enter your field of study");
                if (Validation.isBlank(subjectsValue)) subjects.setError("Add at least one subject");
                if (Validation.isBlank(interestsValue)) interests.setError("Add at least one interest");
                if (Validation.isBlank(availabilityValue)) availability.setError("Add your availability");
                if (mode.getSelectedItemPosition() == 0) {
                    Toast.makeText(this, "Choose a study mode", Toast.LENGTH_SHORT).show();
                }
                if (semesterNumber < 1 || semesterNumber > 12) {
                    semester.setError("Enter a semester from 1 to 12");
                }
                return;
            }
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setEnabled(false);
            repository.execute(() -> {
                int updated = repository.updateStudentProfile(1, nameValue, universityValue,
                        degreeValue, semesterNumber, subjectsValue, interestsValue,
                        modeValue, availabilityValue, bioValue);
                runOnUiThread(() -> {
                    if (updated > 0) {
                        getSharedPreferences("brain_buddy", MODE_PRIVATE).edit()
                                .putBoolean("profile_complete", true).apply();
                        dialog.dismiss();
                        Toast.makeText(this, "Profile saved on this device",
                                Toast.LENGTH_SHORT).show();
                    } else {
                        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setEnabled(true);
                        Toast.makeText(this, "Could not save your profile",
                                Toast.LENGTH_SHORT).show();
                    }
                });
            });
        });
    }
}
