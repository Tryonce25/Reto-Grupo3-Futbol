package com.example.reto_grupo3_futbol;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private ImageView imgDetalle;
    private TextView txtNombre, txtInfoPrincipal, txtInfoSecundaria;
    private Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 1. Inicializar los componentes del layout
        imgDetalle = findViewById(R.id.imgDetalle);
        txtNombre = findViewById(R.id.txtNombreDetalle);
        txtInfoPrincipal = findViewById(R.id.txtInfoPrincipal);
        txtInfoSecundaria = findViewById(R.id.txtInfoSecundaria);
        btnVolver = findViewById(R.id.btnVolver);

        // 2. Recuperar los datos enviados a través del Intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String nombre = extras.getString("nombre");
            String info1 = extras.getString("info1");
            String info2 = extras.getString("info2");
            String imagenBase64 = extras.getString("imagen");

            // Asignar los textos
            txtNombre.setText(nombre);
            txtInfoPrincipal.setText(info1);
            txtInfoSecundaria.setText(info2);

            // 3. Procesar la imagen Base64
            if (imagenBase64 != null && !imagenBase64.isEmpty()) {
                cargarImagenBase64(imagenBase64);
            }
        } else {
            Toast.makeText(this, "Error al cargar detalles", Toast.LENGTH_SHORT).show();
        }

        // 4. Configurar botón para cerrar la actividad
        btnVolver.setOnClickListener(v -> finish());
    }

    /**
     * Decodifica una cadena Base64 y la coloca en el ImageView.
     */
    private void cargarImagenBase64(String base64String) {
        try {
            // Eliminar encabezado de datos si MongoDB lo incluye (ej: "data:image/jpeg;base64,")
            if (base64String.contains(",")) {
                base64String = base64String.split(",")[1];
            }

            byte[] decodedBytes = Base64.decode(base64String, Base64.DEFAULT);
            Bitmap decodedBitmap = BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);

            if (decodedBitmap != null) {
                imgDetalle.setImageBitmap(decodedBitmap);
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Si falla la decodificación, se queda la imagen por defecto del XML
        }
    }
}