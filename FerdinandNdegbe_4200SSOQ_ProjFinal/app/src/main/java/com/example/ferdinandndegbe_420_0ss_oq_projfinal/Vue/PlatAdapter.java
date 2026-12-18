package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Vue;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import com.example.ferdinandndegbe_420_0ss_oq_projfinal.Modele.Plat;
import com.example.ferdinandndegbe_420_0ss_oq_projfinal.R;

public class PlatAdapter extends RecyclerView.Adapter<PlatViewHolder> {
    private List<Plat> plats;
    private LayoutInflater mLayoutInflater;

    public PlatAdapter(List<Plat> plats, Context context) {
        this.plats = plats;
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public PlatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = mLayoutInflater.inflate(R.layout.item_plat, parent, false);
        return new PlatViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull PlatViewHolder holder, int position) {
        Plat plat = plats.get(position);
        holder.ivPlat.setImageResource(plat.getImage());
        holder.tvNom.setText(plat.getNom());
        holder.tvPrix.setText(plat.getPrix());
    }

    @Override
    public int getItemCount() {
        return plats.size();
    }
}
