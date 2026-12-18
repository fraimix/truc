package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Controleur;

import android.content.Context;

import com.example.ferdinandndegbe_420_0ss_oq_projfinal.Modele.AccesLocal;
import com.example.ferdinandndegbe_420_0ss_oq_projfinal.Modele.User;

public class Controle {
    public static final String OK = "OK";
    public static final String PASSWORD_ERRONE = "Password erroné";
    public static final String USER_INTROUVABLE = "User introuvable";
    private static final String MASQUE_USERNAME = "[a-zA-Z0-9 -]{8,}";
    private static final String MASQUE_PASSWORD = "[a-zA-Z0-9 .@$-]{8,14}";
    private static final String MASQUE_EMAIL = "[a-zA-Z0-9.-]{2,}@[a-zA-Z0-9-]{2,}\\.[a-z]{2,4}";
    private AccesLocal accesLocal;

    public Controle(Context context) {
        accesLocal = new AccesLocal(context);
    }

    public boolean usernameValide(String username) {
        return username.matches(MASQUE_USERNAME);
    }

    public boolean passwordValide(String password) {
        return password.matches(MASQUE_PASSWORD);
    }

    public boolean emailValide(String email) {
        return email.matches(MASQUE_EMAIL);
    }

    public boolean userExiste(String username) {
        return accesLocal.recupUser(username) != null;
    }

    public void creerUser(String username, String email, String password) {
        accesLocal.ajout(new User(username, email, password));
    }

    public String verifierConnexion(String username, String password) {
        User user = accesLocal.recupUser(username);
        if (user == null) {
            return USER_INTROUVABLE;
        }
        if (!user.getPassword().equals(password)) {
            return PASSWORD_ERRONE;
        }
        return OK;
    }
}
