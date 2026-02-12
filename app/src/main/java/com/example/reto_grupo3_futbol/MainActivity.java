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
import java.util.ArrayList;
import java.util.List;

// Importaciones necesarias para cuando agregues GSON
// import com.google.gson.Gson;
// import com.google.gson.reflect.TypeToken;
// import java.io.IOException;
// import java.io.InputStream;
// import java.nio.charset.StandardCharsets;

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

        // 1. Inicializar componentes de la UI
        txtBusca = findViewById(R.id.TxtBusca); // Asegúrate que el ID sea TxtBusca en tu XML
        btnBuscar = findViewById(R.id.btnBuscar);
        btnMostrarTodo = findViewById(R.id.BtnMostrarTodo);
        radioGroup = findViewById(R.id.RadioGroup);
        rBtnEquipos = findViewById(R.id.RBtnEquipos); // Asegúrate del ID exacto
        rBtnJugadores = findViewById(R.id.RBtnJugadores); // Asegúrate del ID exacto
        recyclerView = findViewById(R.id.RecyclerView);

        // 2. Configurar RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 3. Cargar datos (Lógica a implementar con JSON)
        cargarDatosDesdeJson();

        // 4. Inicializar Adaptadores
        equipoAdapter = new EquipoAdapter(listaEquipos);
        jugadorAdapter = new JugadorAdapter(listaJugadores);

        // Configuración inicial: mostrar Equipos por defecto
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
        // -----------------------------------------------------------------------
        // TODO: ZONA DE CARGA DE DATOS MONGODB .JSON
        // -----------------------------------------------------------------------
        /*
           INSTRUCCIONES PARA COMPLETAR ESTA PARTE:

           1. Coloca tus archivos .json en la carpeta 'assets' (src/main/assets).
           2. Usa la siguiente lógica dentro de un bloque try-catch:

           try {
               // LEER JSON EQUIPOS
               InputStream isEquipos = getAssets().open("equipos.json");
               int sizeEquipos = isEquipos.available();
               byte[] bufferEquipos = new byte[sizeEquipos];
               isEquipos.read(bufferEquipos);
               isEquipos.close();
               String jsonEquipos = new String(bufferEquipos, StandardCharsets.UTF_8);

               // CONVERTIR A OBJETOS USANDO GSON
               Gson gson = new Gson();
               java.lang.reflect.Type tipoListaEquipos = new com.google.gson.reflect.TypeToken<ArrayList<Equipo>>(){}.getType();
               listaEquipos = gson.fromJson(jsonEquipos, tipoListaEquipos);

               // LEER JSON JUGADORES (Repetir proceso)
               InputStream isJugadores = getAssets().open("jugadores.json");
               int sizeJugadores = isJugadores.available();
               byte[] bufferJugadores = new byte[sizeJugadores];
               isJugadores.read(bufferJugadores);
               isJugadores.close();
               String jsonJugadores = new String(bufferJugadores, StandardCharsets.UTF_8);

               java.lang.reflect.Type tipoListaJugadores = new com.google.gson.reflect.TypeToken<ArrayList<Jugador>>(){}.getType();
               listaJugadores = gson.fromJson(jsonJugadores, tipoListaJugadores);

           } catch (IOException e) {
               e.printStackTrace();
           }
        */

        // --- DATOS DE PRUEBA (BORRAR ESTO CUANDO IMPLEMENTES EL JSON) ---
        // Esto es solo para que la app no crashee si la pruebas sin el JSON
        listaEquipos.add(new Equipo(1, "Real Madrid", "España", "Ancelotti", "Bernabeu", 1902, ""));
        listaEquipos.add(new Equipo(2, "FC Barcelona", "España", "Xavi", "Camp Nou", 1899, ""));

        listaJugadores.add(new Jugador(1, "Bellingham", 20, "Inglaterra", "Mediocentro", 1, "Estrella", ""));
        listaJugadores.add(new Jugador(2, "Vinicius Jr", 23, "Brasil", "Delantero", 1, "Rápido", ""));
        // -----------------------------------------------------------------------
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