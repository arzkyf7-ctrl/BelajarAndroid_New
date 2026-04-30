package com.example.belajarandroid_new;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class gamelistActivity extends AppCompatActivity {
    RecyclerView rv_gamelist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gamelist);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        rv_gamelist = (RecyclerView) findViewById(R.id.recyclerView);
        rv_gamelist.setLayoutManager(new LinearLayoutManager(this));
        rv_gamelist.setAdapter(getAdapterList());
    }

    @NonNull
    private gameAdapter getAdapterList() {
        ArrayList<gamelist_item> gamelistItems = new ArrayList<>();
        gamelist_item game1 = new gamelist_item("Modern Warships", "Arstrom FZE", "4.6(Play Store)", R.drawable.mw, "Lorem ipsum dolor sit amet, consectetuer adipiscing elit.");
        gamelist_item game2 = new gamelist_item("TheoTown", "blueflower/Lobby", "4.7(Play Store)", R.drawable.theo, "Lorem ipsum dolor sit amet, consectetuer adipiscing elit.");
        gamelist_item game3 = new gamelist_item("Geometry Dash", "RobTop Games", "4.6(Play Store)", R.drawable.unnamed, "Lorem ipsum dolor sit amet, consectetuer adipiscing elit.");
        gamelist_item game4 = new gamelist_item("Blue Archive", "Nexon", "4.4(Play Store)", R.drawable.ba, "Lorem ipsum dolor sit amet, consectetuer adipiscing elit.");
        gamelist_item game5 = new gamelist_item("SFS", "Team Curiosity", "4.8(Play Store)", R.drawable.sfs, "Lorem ipsum dolor sit amet, consectetuer adipiscing elit.");
        gamelistItems.add(game1);
        gamelistItems.add(game2);
        gamelistItems.add(game3);
        gamelistItems.add(game4);
        gamelistItems.add(game5);

        System.out.println("jumlah data: "+gamelistItems.size());

        gameAdapter adapter = new gameAdapter(gamelistItems, gamelistItem -> {
            Intent in = new Intent(gamelistActivity.this, gameDetail.class);
            in.putExtra("GAME_TITLE", gamelistItem.getNamagame());
            in.putExtra("DEV", gamelistItem.getDeveloper());
            in.putExtra("GAME_PIC", gamelistItem.getGamePic());
            in.putExtra("GAME_DESC", gamelistItem.getDesc());
            startActivity(in);
        });
        return new gameAdapter(gamelistItems, gamelistItem -> {});
    }
}