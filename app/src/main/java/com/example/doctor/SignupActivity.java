package com.example.doctor;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        EditText ED1 = findViewById(R.id.ed_full_name);
        EditText ED2 = findViewById(R.id.ed_email);
        EditText ED3 = findViewById(R.id.ed_password);
        EditText ED4 = findViewById(R.id.ed_phone);
        CheckBox CB1 = findViewById(R.id.cb_terms);
        Button BT1 = findViewById(R.id.btn_create_account);

        BT1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(SignupActivity.this, "Create Account Clicked", Toast.LENGTH_SHORT).show();
            }
        });
    }
}