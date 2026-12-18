package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Vue;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import com.example.ferdinandndegbe_420_0ss_oq_projfinal.Controleur.Controle;
import com.example.ferdinandndegbe_420_0ss_oq_projfinal.R;

public class RegisterActivity extends AppCompatActivity {
    private EditText edUsername;
    private EditText edEmail;
    private EditText edPassword;
    private Button btnInscription;
    private View baseView;
    private Controle controle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        edUsername = findViewById(R.id.edUsername);
        edEmail = findViewById(R.id.edEmail);
        edPassword = findViewById(R.id.edPassword);
        btnInscription = findViewById(R.id.btnInscription);
        baseView = findViewById(R.id.layoutRegister);
        controle = new Controle(this);

        btnInscription.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                inscrire();
            }
        });
    }

    private void inscrire() {
        String username = edUsername.getText().toString();
        String email = edEmail.getText().toString();
        String password = edPassword.getText().toString();

        if (username.length() == 0) {
            edUsername.requestFocus();
            edUsername.setError(getString(R.string.champ_obligatoire));
        } else if (!controle.usernameValide(username)) {
            edUsername.requestFocus();
            edUsername.setError(getString(R.string.erreur_nom));
        } else if (email.length() == 0) {
            edEmail.requestFocus();
            edEmail.setError(getString(R.string.champ_obligatoire));
        } else if (!controle.emailValide(email)) {
            edEmail.requestFocus();
            edEmail.setError(getString(R.string.erreur_courriel));
        } else if (password.length() == 0) {
            edPassword.requestFocus();
            edPassword.setError(getString(R.string.champ_obligatoire));
        } else if (!controle.passwordValide(password)) {
            edPassword.requestFocus();
            edPassword.setError(getString(R.string.erreur_mdp));
        } else if (controle.userExiste(username)) {
            edUsername.requestFocus();
            edUsername.setError(getString(R.string.nom_existe));
        } else {
            controle.creerUser(username, email, password);
            edUsername.setText("");
            edEmail.setText("");
            edPassword.setText("");
            Snackbar.make(baseView, R.string.compte_cree, Snackbar.LENGTH_INDEFINITE)
                    .setAction(R.string.connexion, new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            finish();
                        }
                    })
                    .show();
        }
    }
}
