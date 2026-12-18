package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Vue;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ferdinandndegbe_420_0ss_oq_projfinal.R;

public class PlatViewHolder extends RecyclerView.ViewHolder {
    ImageView ivPlat;
    TextView tvNom;
    TextView tvPrix;

    public PlatViewHolder(@NonNull View itemView) {
        super(itemView);
        ivPlat = itemView.findViewById(R.id.ivPlat);
        tvNom = itemView.findViewById(R.id.tvNom);
        tvPrix = itemView.findViewById(R.id.tvPrix);
    }
}
