package com.example.doctor.fragmentsold;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.doctor.R;

public class ProfileFragment extends Fragment {

    public ProfileFragment() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        Button BT1 = view.findViewById(R.id.btn_edit_profile);
        Button BT2 = view.findViewById(R.id.btn_about);
        Button BT3 = view.findViewById(R.id.btn_appointment);
        Button BT4 = view.findViewById(R.id.btn_support);
        Button BT5 = view.findViewById(R.id.btn_setting);
        Button BT6 = view.findViewById(R.id.btn_logout);

        BT1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getActivity(), "Edit Profile", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}