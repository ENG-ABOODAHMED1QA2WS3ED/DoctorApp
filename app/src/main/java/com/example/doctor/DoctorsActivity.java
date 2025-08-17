package com.example.doctor;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.doctor.adapter.DoctorAdapter;
import com.example.doctor.models.Doctor;
import java.util.ArrayList;

public class DoctorsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctors);

        ListView LS1 = findViewById(R.id.doctors_listview);

        ArrayList<Doctor> doctorsData = new ArrayList<>();
        doctorsData.add(new Doctor("Dr. Dana Ahmed", "Heart Surgeon, Smart Medical Center", "150$", R.drawable.health_logo, 4.5f));
        doctorsData.add(new Doctor("Dr. Mohammed Ali", "Dental Surgeon, Smile Clinic", "100$", R.drawable.health_logo, 5.0f));
        doctorsData.add(new Doctor("Dr. Sara Khalil", "General Doctor, Family Care", "50$", R.drawable.health_logo, 4.0f));
        doctorsData.add(new Doctor("Dr. Omar Hassan", "Heart Surgeon, City Hospital", "170$", R.drawable.health_logo, 4.5f));

        DoctorAdapter adapter = new DoctorAdapter(this, doctorsData);

        LS1.setAdapter(adapter);
    }
}