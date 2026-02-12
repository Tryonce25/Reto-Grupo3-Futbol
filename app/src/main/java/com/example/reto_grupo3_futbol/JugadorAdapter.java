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
        holder.txtPosicion.setText("Posición: " + jugador.getPosicion());
        holder.txtNacionalidad.setText("Nacionalidad: " + jugador.getNacionalidad());

        if (jugador.getImagen() != null && !jugador.getImagen().isEmpty()) {
            try {
                byte[] decodedString = Base64.decode(jugador.getImagen(), Base64.DEFAULT);
                Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
                holder.imgFoto.setImageBitmap(decodedByte);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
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