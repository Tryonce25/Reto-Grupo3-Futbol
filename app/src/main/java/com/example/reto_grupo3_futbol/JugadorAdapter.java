package com.example.reto_grupo3_futbol;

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

    public JugadorAdapter(List<Jugador> listaJugadores) {
        this.listaJugadores = listaJugadores;
    }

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
        // ... tus otros sets (posición, nacionalidad, etc.) ...

        // CONFIGURAR EL CLIC EN LA TARJETA
        holder.itemView.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(v.getContext(), DetailActivity.class);

            intent.putExtra("nombre", jugador.getNombre());
            intent.putExtra("info1", "Posición: " + jugador.getPosicion() + " | Edad: " + jugador.getEdad());
            intent.putExtra("info2", "Nacionalidad: " + jugador.getNacionalidad() + "\n\nDescripción:\n" + jugador.getDescripcion());
            intent.putExtra("imagen", jugador.getImagen()); // Usando el nuevo nombre de variable

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaJugadores.size();
    }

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