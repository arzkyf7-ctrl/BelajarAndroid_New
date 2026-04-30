package com.example.belajarandroid_new;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class confirmRegister extends AppCompatActivity {

    TextView textViewName;
    TextView textViewEmail;
    TextView textViewCity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirm_register);

        textViewName = (TextView) findViewById(R.id.textnama);
        textViewEmail = (TextView) findViewById(R.id.textemail);
        textViewCity = (TextView) findViewById(R.id.textcity);

        String fullName = getIntent().getStringExtra("username");
        String email = getIntent().getStringExtra("email");
        String city = getIntent().getStringExtra("city");
        textViewName.setText("Nama : " + fullName);
        textViewEmail.setText("e-mail : " + email);
        textViewCity.setText("kota : " + city);
    }
}