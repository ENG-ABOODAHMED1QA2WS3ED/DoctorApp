package com.example.doctor;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.example.doctor.fragmentsold.HomeFragment;
import com.example.doctor.fragmentsold.NavigationFragment;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        if (savedInstanceState == null) {
            Fragment homeFragment = new HomeFragment();
            Fragment navigationFragment = new NavigationFragment();

            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

            fragmentTransaction.replace(R.id.main_content_frame, homeFragment);
            fragmentTransaction.replace(R.id.navigation_frame, navigationFragment);

            fragmentTransaction.commit();
        }
    }
}