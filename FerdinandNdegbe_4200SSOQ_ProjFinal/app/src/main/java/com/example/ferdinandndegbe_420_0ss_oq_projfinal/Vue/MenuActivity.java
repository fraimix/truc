package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Vue;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ferdinandndegbe_420_0ss_oq_projfinal.R;

public class MenuActivity extends AppCompatActivity {
    private Button btnCatalogue;
    private Button btnGalerie;
    private Button btnSondage;
    private Button btnDeconnexion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        btnCatalogue = findViewById(R.id.btnCatalogue);
        btnGalerie = findViewById(R.id.btnGalerie);
        btnSondage = findViewById(R.id.btnSondage);
        btnDeconnexion = findViewById(R.id.btnDeconnexion);

        btnCatalogue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MenuActivity.this, CatalogueActivity.class));
            }
        });

        btnGalerie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MenuActivity.this, GalerieActivity.class));
            }
        });

        btnSondage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MenuActivity.this, SondageActivity.class));
            }
        });

        btnDeconnexion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MenuActivity.this, LoginActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);
                finish();
            }
        });
    }
}
