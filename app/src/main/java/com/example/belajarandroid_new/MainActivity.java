package com.example.belajarandroid_new;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText editText_fullName;
    EditText editText_email;
    EditText editText_city;
    Button buttonRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        editText_fullName = (EditText) findViewById(R.id.editText_fullname);
        editText_email = (EditText) findViewById(R.id.editText_email);
        editText_city = (EditText) findViewById(R.id.editText_city);
        buttonRegister = (Button) findViewById(R.id.btnRegister);
        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fullName = editText_fullName.getText().toString();
                String email = editText_email.getText().toString();
                String city = editText_city.getText().toString();

                if (city == null || fullName == null || email == null) {
                    Toast.makeText(MainActivity.this, "Penuhi kolom terlebih dahulu!", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MainActivity.this, "anything", Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(MainActivity.this, gamelistActivity.class);
                    startActivity(intent);
                }
            }
        });
        SharedPreferences sharedPreferences = getSharedPreferences("UserPref", MODE_PRIVATE);
        String savedName=sharedPreferences.getString("username", "");
        String savedEmail=sharedPreferences.getString("email", "");
        String savedAddress=sharedPreferences.getString("adress", "");

        editText_fullName.setText(savedName);
        editText_email.setText(savedEmail);
        editText_city.setText(savedAddress);
    }
    @Override
    protected void onPause(){
        super.onPause();
        SharedPreferences sharePref=getSharedPreferences("user_pref", MODE_PRIVATE);
        SharedPreferences.Editor editor=sharePref.edit();
        editor.putString("username", editText_fullName.getText().toString());
        editor.putString("email", editText_email.getText().toString());
        editor.putString("adress", editText_city.getText().toString());
        editor.apply();
    }
}