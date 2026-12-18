package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Vue;

import android.content.res.Resources;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import com.example.ferdinandndegbe_420_0ss_oq_projfinal.Modele.Plat;
import com.example.ferdinandndegbe_420_0ss_oq_projfinal.R;

public class CatalogueActivity extends AppCompatActivity {
    private RecyclerView rvPlats;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalogue);

        rvPlats = findViewById(R.id.rvPlats);

        Resources res = getResources();
        String[] noms = res.getStringArray(R.array.names);
        String[] prix = res.getStringArray(R.array.prices);

        List<Plat> plats = new ArrayList<>();
        for (int i = 0; i < noms.length; i++) {
            int image = res.getIdentifier("plat" + (i + 1), "drawable", getPackageName());
            plats.add(new Plat(noms[i], prix[i], image));
        }

        rvPlats.setLayoutManager(new GridLayoutManager(this, 2));
        rvPlats.setAdapter(new PlatAdapter(plats, this));
    }
}
