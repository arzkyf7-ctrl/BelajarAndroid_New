package com.example.belajarandroid_new;

import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;


public class adapterListSiswa extends RecyclerView.Adapter<adapterListSiswa.ViewHolder> {

    private List<siswaModel> listSiswa;

    //objek listener untuk menyambungkan ke activity
    OnItemClickListener listener;

    //interface class
    public interface OnItemClickListener {
        void onItemClick(siswaModel siswa);
    }

    // constructor
    //ditambahkan listener untuk menyambungkan ke activity
    public adapterListSiswa(ArrayList<siswaModel> listSiswa, OnItemClickListener listener) {
        this.listSiswa = listSiswa;
        this.listener = listener;
    }

    // ViewHolder
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView textview_nama;
        TextView textview_absen;
        TextView textview_alamat;
        ImageView image_foto;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
//mebnghubungkan widget dengan komponen findview
            textview_nama = itemView.findViewById(R.id.nama_siswa);
            textview_nama.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int posisi = getAdapterPosition();
                    listener.onItemClick(listSiswa.get(posisi));
                }
            });
        }
    }

    @NonNull
    @Override
    public adapterListSiswa.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_siswa_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        siswaModel data = listSiswa.get(position);
        holder.textview_nama.setText(data.getNama());
        holder.textview_absen.setText(data.getAbsen());
        holder.textview_alamat.setText(data.getAlamat());
        holder.image_foto.setImageResource(data.getImageUrl());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(v.getContext(), "Halo, " + data.getNama(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return listSiswa.size();
    }
}
