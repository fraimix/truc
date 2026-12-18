package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Modele;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.ferdinandndegbe_420_0ss_oq_projfinal.Outils.MySQLiteOpenHelper;

public class AccesLocal {
    private static final String NOM_BASE = "users.db";
    private static final int VERSION_BASE = 1;
    private MySQLiteOpenHelper bdAccess;
    private SQLiteDatabase bd;

    public AccesLocal(Context context) {
        bdAccess = new MySQLiteOpenHelper(context, NOM_BASE, null, VERSION_BASE);
    }

    public void ajout(User user) {
        bd = bdAccess.getWritableDatabase();
        bd.execSQL("insert into User (Username, Password, Email) values (?, ?, ?)",
                new Object[]{user.getUsername(), user.getPassword(), user.getEmail()});
    }

    public User recupUser(String username) {
        User user = null;
        bd = bdAccess.getReadableDatabase();
        Cursor c = bd.rawQuery("select Username, Password, Email from User where Username = ?",
                new String[]{username});
        c.moveToLast();
        if (!c.isAfterLast()) {
            user = new User(c.getString(0), c.getString(2), c.getString(1));
        }
        c.close();
        return user;
    }
}
