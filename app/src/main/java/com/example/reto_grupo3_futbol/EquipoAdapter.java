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

public class EquipoAdapter extends RecyclerView.Adapter<EquipoAdapter.EquipoViewHolder> {

    private List<Equipo> listaEquipos;

    public EquipoAdapter(List<Equipo> listaEquipos) {
        this.listaEquipos = listaEquipos;
    }

    public void setListaFiltrada(List<Equipo> listaFiltrada) {
        this.listaEquipos = listaFiltrada;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public EquipoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_equipo, parent, false);
        return new EquipoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EquipoViewHolder holder, int position) {
        Equipo equipo = listaEquipos.get(position);
        holder.txtNombre.setText(equipo.getNombre());
        // ... tus otros sets (director, estadio, etc.) ...

        // CONFIGURAR EL CLIC EN LA TARJETA
        holder.itemView.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(v.getContext(), DetailActivity.class);

            // Pasamos los datos con las "llaves" que espera DetailActivity
            intent.putExtra("nombre", equipo.getNombre());
            intent.putExtra("info1", "País: " + equipo.getPais_origen() + " | Fundado: " + equipo.getAnyo_fundacion());
            intent.putExtra("info2", "Director Técnico: " + equipo.getDirector() + "\nEstadio: " + equipo.getEstadio());
            intent.putExtra("imagen", equipo.getImagen()); // Usando el nuevo nombre de variable

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaEquipos.size();
    }

    public static class EquipoViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtDirector, txtEstadio;
        ImageView imgFoto;

        public EquipoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombreEquipo);
            txtDirector = itemView.findViewById(R.id.txtDirector);
            txtEstadio = itemView.findViewById(R.id.txtEstadio);
            imgFoto = itemView.findViewById(R.id.imgEquipo);
        }
    }
}