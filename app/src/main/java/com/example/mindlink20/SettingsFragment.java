package com.example.mindlink20;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;


import com.google.firebase.auth.FirebaseAuth;

public class SettingsFragment extends Fragment {

    private Switch swJournalReminder;
    private Button btnLogout, btnClearData, btnAppLock, btnLight, btnDark, btnChangeAccount;
    private TextView tvLanguageSelected;

    private SharedPreferences prefs;

    public SettingsFragment() { /* required empty constructor */ }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_settings, container, false);

        swJournalReminder = root.findViewById(R.id.swJournalReminder);
        btnLogout = root.findViewById(R.id.btnLogout);
        btnClearData = root.findViewById(R.id.btnClearData);
        btnAppLock = root.findViewById(R.id.btnAppLock);
        btnLight = root.findViewById(R.id.btnLight);
        btnDark = root.findViewById(R.id.btnDark);
        btnChangeAccount = root.findViewById(R.id.btnChangeAccount);
        tvLanguageSelected = root.findViewById(R.id.tvLanguageSelected);

        prefs = requireActivity().getSharedPreferences("mindlink_prefs", 0);

        // load saved reminder state
        boolean reminderOn = prefs.getBoolean("journal_reminder", false);
        swJournalReminder.setChecked(reminderOn);

        swJournalReminder.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("journal_reminder", isChecked).apply();
            Toast.makeText(getContext(), isChecked ? "Journal reminders ON" : "Journal reminders OFF",
                    Toast.LENGTH_SHORT).show();
            // TODO: schedule/cancel notification alarm here if you implement reminders
        });

        // Theme buttons
        btnLight.setOnClickListener(v -> {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            prefs.edit().putString("theme", "light").apply();
        });

        btnDark.setOnClickListener(v -> {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            prefs.edit().putString("theme", "dark").apply();
        });

        // Logout
        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Intent i = new Intent(getActivity(), SignInActivity.class);
            startActivity(i);
            requireActivity().finish();
        });

        // Clear data (example: clear local prefs)
        btnClearData.setOnClickListener(v -> {
            // If you store journals locally, clear them here. For now clear prefs demo:
            prefs.edit().remove("journal_reminder").apply();
            Toast.makeText(getContext(), "Journal data cleared (demo).", Toast.LENGTH_SHORT).show();
        });

        // App Lock (placeholder)
        btnAppLock.setOnClickListener(v -> {
            Toast.makeText(getContext(), "App Lock not implemented yet.", Toast.LENGTH_SHORT).show();
        });

        // Change account (sign out & go to sign-in)
        btnChangeAccount.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Intent i = new Intent(getActivity(), SignInActivity.class);
            startActivity(i);
            requireActivity().finish();
        });

        // TODO: language picker: show dialog and save selection
        tvLanguageSelected.setOnClickListener(v -> {
            // simple demo toggling english/ind
            String current = prefs.getString("language", "English");
            String next = current.equals("English") ? "Bahasa" : "English";
            prefs.edit().putString("language", next).apply();
            tvLanguageSelected.setText(next);
            Toast.makeText(getContext(), "Language set to " + next, Toast.LENGTH_SHORT).show();
        });

        // set initial language text
        tvLanguageSelected.setText(prefs.getString("language", "English"));

        return root;
    }
}
