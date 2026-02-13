package com.example.reto_grupo3_futbol;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class JugadorAdapter extends RecyclerView.Adapter<JugadorAdapter.JugadorViewHolder> {
    private List<Jugador> listaJugadores;

    public JugadorAdapter(List<Jugador> listaJugadores) { this.listaJugadores = listaJugadores; }

    public void setListaFiltrada(List<Jugador> listaFiltrada) {
        this.listaJugadores = listaFiltrada;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public JugadorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_jugador, parent, false);
        return new JugadorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JugadorViewHolder holder, int position) {
        Jugador jugador = listaJugadores.get(position);
        holder.txtNombre.setText(jugador.getNombre());
        holder.txtPosicion.setText("Posición: " + jugador.getPosicion());
        holder.txtNacionalidad.setText("Nacionalidad: " + jugador.getNacionalidad());

        String imgStr = jugador.getImagen();
        if (imgStr != null && !imgStr.isEmpty()) {
            try {
                if (imgStr.contains(",")) imgStr = imgStr.split(",")[1];
                byte[] decoded = Base64.decode(imgStr, Base64.DEFAULT);
                Bitmap bmp = BitmapFactory.decodeByteArray(decoded, 0, decoded.length);
                holder.imgFoto.setImageBitmap(bmp);
            } catch (Exception e) { e.printStackTrace(); }
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetailActivity.class);
            intent.putExtra("nombre", jugador.getNombre());
            intent.putExtra("info1", jugador.getPosicion() + " | " + jugador.getEdad() + " años");
            intent.putExtra("info2", "Nacionalidad: " + jugador.getNacionalidad() + "\n\n" + jugador.getDescripcion());
            intent.putExtra("imagen", jugador.getImagen());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return listaJugadores.size(); }

    public static class JugadorViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtPosicion, txtNacionalidad;
        ImageView imgFoto;
        public JugadorViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombreJugador);
            txtPosicion = itemView.findViewById(R.id.txtPosicion);
            txtNacionalidad = itemView.findViewById(R.id.txtNacionalidad);
            imgFoto = itemView.findViewById(R.id.imgJugador);
        }
    }
}