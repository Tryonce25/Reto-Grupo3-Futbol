package com.example.reto_grupo3_futbol;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView img = findViewById(R.id.imgDetalle);
        TextView nombre = findViewById(R.id.txtNombreDetalle);
        TextView info1 = findViewById(R.id.txtInfoPrincipal);
        TextView info2 = findViewById(R.id.txtInfoSecundaria);
        Button btnVolver = findViewById(R.id.btnVolver);

        Bundle datos = getIntent().getExtras();
        if (datos != null) {
            nombre.setText(datos.getString("nombre"));
            info1.setText(datos.getString("info1"));
            info2.setText(datos.getString("info2"));

            String imgBase64 = datos.getString("imagen");
            if (imgBase64 != null && !imgBase64.isEmpty()) {
                try {
                    // Limpiar encabezado si existe
                    if (imgBase64.contains(",")) imgBase64 = imgBase64.split(",")[1];
                    byte[] decoded = Base64.decode(imgBase64, Base64.DEFAULT);
                    Bitmap bitmap = BitmapFactory.decodeByteArray(decoded, 0, decoded.length);
                    img.setImageBitmap(bitmap);
                } catch (Exception e) { e.printStackTrace(); }
            }
        }
        btnVolver.setOnClickListener(v -> finish());
    }
}