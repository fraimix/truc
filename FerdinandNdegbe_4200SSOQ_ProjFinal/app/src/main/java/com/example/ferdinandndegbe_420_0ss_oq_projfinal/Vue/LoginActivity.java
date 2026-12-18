package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Vue;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import com.example.ferdinandndegbe_420_0ss_oq_projfinal.Controleur.Controle;
import com.example.ferdinandndegbe_420_0ss_oq_projfinal.R;

public class LoginActivity extends AppCompatActivity {
    private EditText edUsername;
    private EditText edPassword;
    private Button btnConnexion;
    private Button btnCreerCompte;
    private View baseView;
    private Controle controle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edUsername = findViewById(R.id.edUsername);
        edPassword = findViewById(R.id.edPassword);
        btnConnexion = findViewById(R.id.btnConnexion);
        btnCreerCompte = findViewById(R.id.btnCreerCompte);
        baseView = findViewById(R.id.layoutLogin);
        controle = new Controle(this);

        btnConnexion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                connecter();
            }
        });

        btnCreerCompte.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ouvrirInscription();
            }
        });
    }

    private void connecter() {
        String username = edUsername.getText().toString();
        String password = edPassword.getText().toString();

        if (username.length() == 0) {
            edUsername.requestFocus();
            edUsername.setError(getString(R.string.champ_obligatoire));
        } else if (!controle.usernameValide(username)) {
            edUsername.requestFocus();
            edUsername.setError(getString(R.string.erreur_nom));
        } else if (password.length() == 0) {
            edPassword.requestFocus();
            edPassword.setError(getString(R.string.champ_obligatoire));
        } else if (!controle.passwordValide(password)) {
            edPassword.requestFocus();
            edPassword.setError(getString(R.string.erreur_mdp));
        } else {
            String resultat = controle.verifierConnexion(username, password);
            if (resultat.equals(Controle.USER_INTROUVABLE)) {
                Snackbar.make(baseView, R.string.compte_introuvable, Snackbar.LENGTH_LONG)
                        .setAction(R.string.creer_compte, new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                ouvrirInscription();
                            }
                        })
                        .show();
            } else if (resultat.equals(Controle.PASSWORD_ERRONE)) {
                Snackbar.make(baseView, R.string.mdp_incorrect, Snackbar.LENGTH_LONG).show();
            } else {
                Intent i = new Intent(LoginActivity.this, MenuActivity.class);
                startActivity(i);
                finish();
            }
        }
    }

    private void ouvrirInscription() {
        Intent i = new Intent(LoginActivity.this, RegisterActivity.class);
        startActivity(i);
    }
}
