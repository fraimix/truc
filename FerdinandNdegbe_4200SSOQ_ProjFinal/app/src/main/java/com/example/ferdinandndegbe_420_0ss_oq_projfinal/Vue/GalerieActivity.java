package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Vue;

import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.ViewSwitcher;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ferdinandndegbe_420_0ss_oq_projfinal.R;

public class GalerieActivity extends AppCompatActivity {
    private static final int NB_IMAGES = 22;
    private ImageSwitcher isGalerie;
    private Button btnPrecedent;
    private Button btnSuivant;
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_galerie);

        isGalerie = findViewById(R.id.isGalerie);
        btnPrecedent = findViewById(R.id.btnPrecedent);
        btnSuivant = findViewById(R.id.btnSuivant);

        isGalerie.setFactory(new ViewSwitcher.ViewFactory() {
            @Override
            public View makeView() {
                ImageView iv = new ImageView(getApplicationContext());
                iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
                iv.setLayoutParams(new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT));
                return iv;
            }
        });
        isGalerie.setInAnimation(AnimationUtils.loadAnimation(this, android.R.anim.fade_in));
        isGalerie.setOutAnimation(AnimationUtils.loadAnimation(this, android.R.anim.fade_out));

        btnPrecedent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentIndex > 0) {
                    currentIndex--;
                    afficherImage();
                }
            }
        });

        btnSuivant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentIndex < NB_IMAGES - 1) {
                    currentIndex++;
                    afficherImage();
                }
            }
        });

        afficherImage();
    }

    private void afficherImage() {
        int resId = getResources().getIdentifier("plat" + (currentIndex + 1), "drawable", getPackageName());
        isGalerie.setImageResource(resId);
        btnPrecedent.setEnabled(currentIndex > 0);
        btnSuivant.setEnabled(currentIndex < NB_IMAGES - 1);
    }
}
