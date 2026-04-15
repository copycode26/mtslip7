package com.example.practical;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class Welcome extends AppCompatActivity {

    TextView txt;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);
        txt= findViewById(R.id.txt);

        Intent i = getIntent();

        txt.setText("Name: "+i.getStringExtra("FirstName")+i.getStringExtra("MiddleName")+i.getStringExtra("LastName")+"\n"+
                "Date of Birth: "+i.getStringExtra("DOB")+"\n"+
                "Address: "+i.getStringExtra("Address")+"\n"+
                "Email: "+i.getStringExtra("Email"));
    }
}