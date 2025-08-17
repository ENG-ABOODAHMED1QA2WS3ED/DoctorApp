package com.example.doctor.fragmentsold;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.doctor.DoctorsActivity;
import com.example.doctor.HomeActivity;
import com.example.doctor.ProfileActivity;
import com.example.doctor.R;

public class NavigationFragment extends Fragment {

    public NavigationFragment() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_navigation, container, false);

        ImageView ImV1 = view.findViewById(R.id.nav_home);
        ImageView ImV2 = view.findViewById(R.id.nav_search);
        ImageView ImV3 = view.findViewById(R.id.nav_chat);
        ImageView ImV4 = view.findViewById(R.id.nav_profile);

        ImV1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent a = new Intent(getActivity(), HomeActivity.class);
                startActivity(a);
            }
        });

        ImV2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent c = new Intent(getActivity(), DoctorsActivity.class);
                startActivity(c);
            }
        });

        ImV3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getActivity(), "Chat Clicked", Toast.LENGTH_SHORT).show();
            }
        });

        ImV4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent b = new Intent(getActivity(), ProfileActivity.class);
                startActivity(b);
            }
        });

        return view;
    }
}