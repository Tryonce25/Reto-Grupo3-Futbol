package com.example.reto_grupo3_futbol;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

// Importaciones necesarias para cuando agregues GSON
import com.google.gson.Gson;


public class MainActivity extends AppCompatActivity {

    private EditText txtBusca;
    private Button btnBuscar, btnMostrarTodo;
    private RadioGroup radioGroup;
    private RadioButton rBtnEquipos, rBtnJugadores;
    private RecyclerView recyclerView;

    // Listas de datos
    private List<Equipo> listaEquipos = new ArrayList<>();
    private List<Jugador> listaJugadores = new ArrayList<>();

    // Adaptadores
    private EquipoAdapter equipoAdapter;
    private JugadorAdapter jugadorAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize UI
        txtBusca = findViewById(R.id.TxtBusca);
        btnBuscar = findViewById(R.id.btnBuscar);
        btnMostrarTodo = findViewById(R.id.BtnMostrarTodo);
        radioGroup = findViewById(R.id.RadioGroup);
        rBtnEquipos = findViewById(R.id.RBtnEquipos);
        rBtnJugadores = findViewById(R.id.RBtnJugadores);
        recyclerView = findViewById(R.id.RecyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 2. Load data FIRST
        cargarDatosDesdeJson();

        // 3. Initialize Adapters WITH the loaded data
        equipoAdapter = new EquipoAdapter(listaEquipos);
        jugadorAdapter = new JugadorAdapter(listaJugadores);

        // 4. Default view
        recyclerView.setAdapter(equipoAdapter);

        // 5. Listeners (Comportamiento de botones)

        // Cambio de Radio Button (Equipos vs Jugadores)
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.RBtnEquipos) {
                    recyclerView.setAdapter(equipoAdapter);

                } else if (checkedId == R.id.RBtnJugadores) {
                    recyclerView.setAdapter(jugadorAdapter);
                }
            }
        });

        // Botón Buscar
        btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textoBusqueda = txtBusca.getText().toString().trim().toLowerCase();

                if (textoBusqueda.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Por favor, escribe un nombre", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (rBtnEquipos.isChecked()) {
                    filtrarListaEquipos(textoBusqueda);
                } else {
                    filtrarListaJugadores(textoBusqueda);
                }
            }
        });

        // Botón Mostrar Todo
        btnMostrarTodo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtBusca.setText(""); // Limpiar buscador

                if (rBtnEquipos.isChecked()) {
                    equipoAdapter.setListaFiltrada(listaEquipos); // Restaurar lista completa
                } else {
                    jugadorAdapter.setListaFiltrada(listaJugadores); // Restaurar lista completa
                }
            }
        });

    }

    private void cargarDatosDesdeJson() {
        try {
            Gson gson = new Gson();

            // LOAD EQUIPOS
            String jsonEquipos = readStringFromAssets("equipos.json");
            java.lang.reflect.Type tipoListaEquipos = new com.google.gson.reflect.TypeToken<ArrayList<Equipo>>(){}.getType();
            List<Equipo> tempEquipos = gson.fromJson(jsonEquipos, tipoListaEquipos);
            if (tempEquipos != null) listaEquipos.addAll(tempEquipos);

            // LOAD JUGADORES
            String jsonJugadores = readStringFromAssets("jugadores.json");
            java.lang.reflect.Type tipoListaJugadores = new com.google.gson.reflect.TypeToken<ArrayList<Jugador>>(){}.getType();
            List<Jugador> tempJugadores = gson.fromJson(jsonJugadores, tipoListaJugadores);
            if (tempJugadores != null) listaJugadores.addAll(tempJugadores);

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error loading JSON files", Toast.LENGTH_SHORT).show();
        }
    }
    private String readStringFromAssets(String fileName) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        try (InputStream is = getAssets().open(fileName);
             java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(is, StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line);
            }
        }
        return stringBuilder.toString();
    }

    private void filtrarListaEquipos(String texto) {
        List<Equipo> listaFiltrada = new ArrayList<>();
        for (Equipo item : listaEquipos) {
            if (item.getNombre().toLowerCase().contains(texto)) {
                listaFiltrada.add(item);
            }
        }
        equipoAdapter.setListaFiltrada(listaFiltrada);
    }

    private void filtrarListaJugadores(String texto) {
        List<Jugador> listaFiltrada = new ArrayList<>();
        for (Jugador item : listaJugadores) {
            if (item.getNombre().toLowerCase().contains(texto)) {
                listaFiltrada.add(item);
            }
        }
        jugadorAdapter.setListaFiltrada(listaFiltrada);
    }
}