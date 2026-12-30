package com.brainbuddy.app.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.brainbuddy.app.R;
import com.brainbuddy.app.fragments.DiscoverFragment;
import com.brainbuddy.app.fragments.GroupsFragment;
import com.brainbuddy.app.fragments.HomeFragment;
import com.brainbuddy.app.fragments.ProfileFragment;
import com.brainbuddy.app.fragments.ScheduleFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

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
    }
}
