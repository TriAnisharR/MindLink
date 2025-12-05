package com.example.mindlink20;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;


public class HomeActivity extends AppCompatActivity {

    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        bottomNav = findViewById(R.id.bottomNav);

        loadFragment(new HomeFragment());

        bottomNav.setOnNavigationItemSelectedListener(item -> {
            Fragment f = null;

            if (item.getItemId() == R.id.nav_home) {
                f = new HomeFragment();
            } else if (item.getItemId() == R.id.nav_journal) {
                f = new JournalFragment();
            } else if (item.getItemId() == R.id.nav_help_center) {
                f = new HelpcenterFragment();
            } else if (item.getItemId() == R.id.nav_profile) {
                f = new ProfileFragment();
            } else if (item.getItemId() == R.id.nav_settings) {
                f = new SettingsFragment();
            }


            return loadFragment(f);
        });
    }

    private boolean loadFragment(Fragment fragment) {
        if (fragment != null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.container, fragment)
                    .commit();
            return true;
        }
        return false;
    }
}
