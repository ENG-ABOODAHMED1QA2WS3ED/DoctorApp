package com.example.doctor.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import com.example.doctor.R;
import com.example.doctor.models.Doctor;
import java.util.ArrayList;

public class DoctorAdapter extends BaseAdapter {
    Context context;
    ArrayList<Doctor> doctorList;
    LayoutInflater inflater;

    public DoctorAdapter(Context context, ArrayList<Doctor> doctorList) {
        this.context = context;
        this.doctorList = doctorList;
        inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {
        return doctorList.size();
    }

    @Override
    public Object getItem(int position) {
        return doctorList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.list_item_doctor, parent, false);
        }

        ImageView ImV1 = convertView.findViewById(R.id.iv_doctor_image);
        TextView TV1 = convertView.findViewById(R.id.tv_doctor_name);
        TextView TV2 = convertView.findViewById(R.id.tv_doctor_specialty);
        RatingBar RB1 = convertView.findViewById(R.id.rb_doctor_rating);
        TextView TV3 = convertView.findViewById(R.id.tv_doctor_price);

        Doctor currentDoctor = doctorList.get(position);

        ImV1.setImageResource(currentDoctor.getImageId());
        TV1.setText(currentDoctor.getName());
        TV2.setText(currentDoctor.getSpecialty());
        RB1.setRating(currentDoctor.getRating());
        TV3.setText(currentDoctor.getPrice());

        return convertView;
    }
}