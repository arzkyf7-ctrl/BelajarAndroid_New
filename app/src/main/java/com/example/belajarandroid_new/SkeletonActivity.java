package com.example.belajarandroid_new;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class SkeletonActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_skeleton);

        SharedPreferences sharedPreferences = getSharedPreferences("UserPref", MODE_PRIVATE);
        String savedUsername = sharedPreferences.getString("username", "");
        String savedEmail=sharedPreferences.getString("email","");
        String savedAdd=sharedPreferences.getString("adress","");

        TextView tvNama=findViewById(R.id.tv_nama);
        TextView tvEmail=findViewById(R.id.tv_email);
        TextView tvAlamat=findViewById(R.id.tv_alamat);
        tvNama.setText(savedUsername);
        tvEmail.setText(savedEmail);
        tvAlamat.setText(savedAdd);
    }
}