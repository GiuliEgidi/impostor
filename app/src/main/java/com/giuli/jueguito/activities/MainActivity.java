package com.giuli.jueguito.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.giuli.jueguito.CantidadJugadores;
import com.giuli.jueguito.Categorias;
import com.giuli.jueguito.R;

import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {
    private CantidadJugadores cantidadJugadores;
    private TextView textCantidad;
    private TextView textPalabra;
    private boolean jugadorSeleccionado = false;
    private boolean categoriaSeleccionada = false;
    private Button btnContinuar;
    private Set<Integer> selectedCategories = new HashSet<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cantidadJugadores = new CantidadJugadores(3);
        textCantidad = findViewById(R.id.textView4);
        textCantidad.setText(String.valueOf(cantidadJugadores.getCantidad()));
        jugadorSeleccionado=cantidadJugadores.getCantidad()>0;

        Button btnMas = findViewById(R.id.button2);
        btnMas.setOnClickListener(v -> {
            cantidadJugadores.aumentar();
            textCantidad.setText(String.valueOf(cantidadJugadores.getCantidad()));
            jugadorSeleccionado = true;
            verificarEstadoBoton();
        });

        Button btnMenos = findViewById(R.id.button);
        btnMenos.setOnClickListener(v -> {
            cantidadJugadores.disminuir();
            textCantidad.setText(String.valueOf(cantidadJugadores.getCantidad()));
            jugadorSeleccionado = true;
            verificarEstadoBoton();
        });

        btnContinuar = findViewById(R.id.button6);
        btnContinuar.setAlpha(0f);
        btnContinuar.setEnabled(false);

        btnContinuar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, UsersActivity.class);
            intent.putExtra("cantidadJugadores", cantidadJugadores.getCantidad());
            startActivity(intent);
        });

        setupCategoryButton((CheckBox) findViewById(R.id.button5)); // Animales
        setupCategoryButton((CheckBox) findViewById(R.id.button8)); // Cosas
        setupCategoryButton((CheckBox) findViewById(R.id.button4)); // Películas
        setupCategoryButton((CheckBox) findViewById(R.id.button3)); // Países
        setupCategoryButton((CheckBox) findViewById(R.id.button9)); // Comidas
        setupCategoryButton((CheckBox) findViewById(R.id.button10)); // Futbol
        setupCategoryButton((CheckBox) findViewById(R.id.button7)); // Aleatorios
    }
    private void animateCategory(CheckBox checkBox) {
        checkBox.animate()
                .scaleX(0.92f)
                .scaleY(0.92f)
                .setDuration(90)
                .withEndAction(() -> checkBox.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(90));
    }
    private void setupCategoryButton(CheckBox checkBox) {
        // estado visual inicial (puedes ajustar)
        checkBox.setAlpha(1f);
        checkBox.setOnClickListener(v -> {
            animateCategory(checkBox);
            int id = checkBox.getId();
            boolean nowSelected;
            if (selectedCategories.contains(id)) {
                selectedCategories.remove(id);
                nowSelected = false;
            } else {
                selectedCategories.add(id);
                nowSelected = true;
            }
            // Actualizar UI del botón para reflejar selección
            checkBox.setAlpha(nowSelected ? 1f : 1f);
            // Actualizar estado global de categorías y evaluar el botón continuar
            categoriaSeleccionada = !selectedCategories.isEmpty();
            verificarEstadoBoton();
        });
    }
    private void verificarEstadoBoton() {
        boolean enabled = jugadorSeleccionado && categoriaSeleccionada;
        if (enabled && btnContinuar.getAlpha() == 0f) {
            btnContinuar.animate().alpha(1f).setDuration(400);
        } else if (!enabled && btnContinuar.getAlpha()==1f) {
            btnContinuar.animate().alpha(0f).setDuration(400);
        }
        btnContinuar.setEnabled(enabled);
    }
    public void onCategoriaSeleccionada(boolean seleccionado) {
        categoriaSeleccionada=seleccionado;
        verificarEstadoBoton();
    }
};
