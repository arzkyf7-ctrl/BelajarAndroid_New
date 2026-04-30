package com.example.belajarandroid_new;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class listSiswa extends AppCompatActivity {
    RecyclerView rv_listsiswa;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_siswa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
//        RecyclerView rv_listsiswa;
        rv_listsiswa = (RecyclerView) findViewById(R.id.rv_listSiswa);
        adapterListSiswa adapter = getAdapterListSiswa();

//        LayoutManager
        rv_listsiswa.setLayoutManager(new LinearLayoutManager(this));
        rv_listsiswa.setAdapter(adapter);
    }

    @NonNull
    private adapterListSiswa getAdapterListSiswa() {
        ArrayList<siswaModel> listDataSiswa = new ArrayList<>();
        siswaModel siswa1 = new siswaModel("Albay", "1", "Jati", R.drawable.dummy_male, "Lorem ipsum dolor sit amet, consectetuer adipiscing elit.");
        siswaModel siswa2 = new siswaModel("Abdillah", "2", "Ngembal",R.drawable.dummy_male, "Lorem ipsum dolor sit amet, consectetuer adipiscing elit.");

        listDataSiswa.add(siswa1);
        listDataSiswa.add(siswa2);

        adapterListSiswa adapter = new adapterListSiswa(listDataSiswa, siswa -> {
            Toast.makeText(this, "hello, "+siswa2.getNama(), Toast.LENGTH_SHORT).show();
            Intent in = new Intent(listSiswa.this, detail_listSiswa.class);
            in.putExtra("nama", siswa1.getNama());
            in.putExtra("detail", siswa2.getDetail());
            startActivity(in);
        });
        return adapter;
    }
}