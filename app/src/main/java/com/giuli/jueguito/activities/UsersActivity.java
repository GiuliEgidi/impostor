package com.giuli.jueguito.activities;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.giuli.jueguito.CantidadJugadores;
import com.giuli.jueguito.R;

public class UsersActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_users);

        int cantidad=getIntent().getIntExtra("cantidadJugadores",1);

        LinearLayout layout=findViewById(R.id.layoutUsers);

        for(int i = 1; i <= cantidad; i++) {
            EditText nombre = new EditText(this);
            nombre.setHint("Nombre jugador " + i);
            layout.addView(nombre);
        }
    }

}
