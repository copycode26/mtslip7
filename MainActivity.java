package com.example.practical;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    EditText fname,mname,lname,dob,addr,email;
    Button btn;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fname = findViewById(R.id.fname);
        mname = findViewById(R.id.mname);
        lname = findViewById(R.id.lname);
        dob = findViewById(R.id.dob);
        addr = findViewById(R.id.addr);
        email = findViewById(R.id.email);

        btn=findViewById(R.id.btn);

        btn.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view){
                String FirstName = fname.getText().toString();
                String MiddleName = mname.getText().toString();
                String LastName = lname.getText().toString();
                String DateOfBirth = dob.getText().toString();
                String Address = addr.getText().toString();
                String Email = email.getText().toString();

                Intent i = new Intent(MainActivity.this, Welcome.class);
                i.putExtra("FirstName",FirstName);
                i.putExtra("MiddleName",MiddleName);
                i.putExtra("LastName",LastName);
                i.putExtra("DOB",DateOfBirth);
                i.putExtra("Address",Address);
                i.putExtra("Email",Email);

                startActivity(i);

            }
        });
    }
}