package com.example.doctor;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.example.doctor.fragmentsold.NavigationFragment;
import com.example.doctor.fragmentsold.ProfileFragment;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        if (savedInstanceState == null) {
            Fragment profileFragment = new ProfileFragment();
            Fragment navigationFragment = new NavigationFragment();

            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

            fragmentTransaction.replace(R.id.main_content_frame, profileFragment);
            fragmentTransaction.replace(R.id.navigation_frame, navigationFragment);

            fragmentTransaction.commit();
        }
    }
}