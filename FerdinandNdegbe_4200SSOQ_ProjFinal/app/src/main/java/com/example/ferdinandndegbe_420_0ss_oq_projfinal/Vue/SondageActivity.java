package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Vue;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;

import com.example.ferdinandndegbe_420_0ss_oq_projfinal.Modele.Question;
import com.example.ferdinandndegbe_420_0ss_oq_projfinal.R;

public class SondageActivity extends AppCompatActivity {
    private TextView tvNumero;
    private TextView tvQuestion;
    private TextView tvMerci;
    private RadioGroup rgReponses;
    private RadioButton[] rbReponses;
    private Button btnPrecedent;
    private Button btnSuivant;
    private int currentQuestionIndex = 0;
    private int[] choix;
    private boolean affichageEnCours = false;
    private Question[] sondage = new Question[]{
            new Question(R.string.question1, new int[]{R.string.Q1R1, R.string.Q1R2, R.string.Q1R3}),
            new Question(R.string.question2, new int[]{R.string.Q2R1, R.string.Q2R2, R.string.Q2R3}),
            new Question(R.string.question3, new int[]{R.string.Q3R1, R.string.Q3R2, R.string.Q3R3}),
            new Question(R.string.question4, new int[]{R.string.Q4R1, R.string.Q4R2, R.string.Q4R3})
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sondage);

        tvNumero = findViewById(R.id.tvNumero);
        tvQuestion = findViewById(R.id.tvQuestion);
        tvMerci = findViewById(R.id.tvMerci);
        rgReponses = findViewById(R.id.rgReponses);
        rbReponses = new RadioButton[]{
                findViewById(R.id.rbReponse1),
                findViewById(R.id.rbReponse2),
                findViewById(R.id.rbReponse3)
        };
        btnPrecedent = findViewById(R.id.btnPrecedent);
        btnSuivant = findViewById(R.id.btnSuivant);

        choix = new int[sondage.length];
        Arrays.fill(choix, -1);

        rgReponses.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (affichageEnCours) {
                    return;
                }
                for (int i = 0; i < rbReponses.length; i++) {
                    if (rbReponses[i].getId() == checkedId) {
                        choix[currentQuestionIndex] = i;
                    }
                }
                majBoutons();
            }
        });

        btnPrecedent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentQuestionIndex > 0) {
                    currentQuestionIndex--;
                    showQuestion();
                }
            }
        });

        btnSuivant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentQuestionIndex < sondage.length - 1) {
                    currentQuestionIndex++;
                    showQuestion();
                }
            }
        });

        showQuestion();
    }

    private void showQuestion() {
        affichageEnCours = true;
        Question q = sondage[currentQuestionIndex];
        tvNumero.setText((currentQuestionIndex + 1) + " / " + sondage.length);
        tvQuestion.setText(q.getQuestion());
        rgReponses.clearCheck();
        for (int i = 0; i < rbReponses.length; i++) {
            rbReponses[i].setText(q.getReponses()[i]);
        }
        if (choix[currentQuestionIndex] != -1) {
            rbReponses[choix[currentQuestionIndex]].setChecked(true);
        }
        affichageEnCours = false;
        majBoutons();
    }

    private void majBoutons() {
        boolean repondu = choix[currentQuestionIndex] != -1;
        boolean derniere = currentQuestionIndex == sondage.length - 1;
        btnPrecedent.setEnabled(currentQuestionIndex > 0);
        btnSuivant.setEnabled(repondu && !derniere);
        tvMerci.setVisibility(repondu && derniere ? View.VISIBLE : View.GONE);
    }
}
