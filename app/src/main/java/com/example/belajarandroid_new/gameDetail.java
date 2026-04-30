package com.example.belajarandroid_new;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class gameDetail extends AppCompatActivity {

    private ImageView gameBanner;
    private TextView gameTitle, desc;
    private Button btnPlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        gameBanner=findViewById(R.id.gameBanner);
        gameTitle=findViewById(R.id.gameTitle);
        desc=findViewById(R.id.gameDescription);
        btnPlay=findViewById(R.id.btnPlay);

        String titleGame = getIntent().getStringExtra("GAME_TITLE");
        String descGame = getIntent().getStringExtra("GAME_DESC");
        int imagePic=getIntent().getIntExtra("GAME_PIC", 0);
        String devName=getIntent().getStringExtra("DEV");
        if (titleGame != null) {
            gameTitle.setText(titleGame);
        }
        if (descGame != null) {
            desc.setText(descGame);
        }
        if (imagePic!=0){
            gameBanner.setImageResource(imagePic);
        }
        if (devName != null) {
            desc.setText(devName);
        }
    }
}