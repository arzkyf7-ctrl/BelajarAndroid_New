package com.example.belajarandroid_new;

import android.view.LayoutInflater;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;


public class gameAdapter extends RecyclerView.Adapter<gameAdapter.myViewHolder> {
    private List<gamelist_item> itemList;
    OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(gamelist_item gamelistItem);
    }

    public gameAdapter(ArrayList<gamelist_item> itemList, OnItemClickListener listener) {
        this.itemList = itemList;
        this.listener = listener;
    }

    public class myViewHolder extends RecyclerView.ViewHolder {
        TextView tv_namaGame;
        TextView tv_developer;
        TextView tv_rating;
        ImageView iv_imagePic;
        TextView tv_desk;

        public myViewHolder(@NonNull View itemView) {
            super(itemView);
            tv_namaGame = itemView.findViewById(R.id.tv_namaGame);
            tv_developer=itemView.findViewById(R.id.tv_developer);
            tv_rating=itemView.findViewById(R.id.tv_rating);
            iv_imagePic=itemView.findViewById(R.id.iv_gambar);
            tv_desk=itemView.findViewById(R.id.tv_desc);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int posisi = getAdapterPosition();
                    if (posisi != RecyclerView.NO_POSITION) {
                        listener.onItemClick(itemList.get(posisi));
                    }
                }
            });
        }
    }

    @NonNull
    @Override
    public gameAdapter.myViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.game_card, parent, false);
        return new myViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull myViewHolder holder, int position) {
        gamelist_item item = itemList.get(position);
        holder.tv_namaGame.setText(item.getNamagame());
        holder.tv_developer.setText(item.getDeveloper());
        holder.tv_rating.setText(item.getRating());
        holder.iv_imagePic.setImageResource(item.getGamePic());
        holder.tv_desk.setText(item.getDesc());
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }
}
