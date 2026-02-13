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

public class EquipoAdapter extends RecyclerView.Adapter<EquipoAdapter.EquipoViewHolder> {
    private List<Equipo> listaEquipos;

    public EquipoAdapter(List<Equipo> listaEquipos) { this.listaEquipos = listaEquipos; }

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
        holder.txtDirector.setText("Director: " + equipo.getDirector());
        holder.txtEstadio.setText("Estadio: " + equipo.getEstadio());

        // Cargar imagen en la lista con el base 64 decoder
        String imgStr = equipo.getImagen();
        if (imgStr != null && !imgStr.isEmpty()) {
            try {
                if (imgStr.contains(",")) imgStr = imgStr.split(",")[1];
                byte[] decoded = Base64.decode(imgStr, Base64.DEFAULT);
                Bitmap bmp = BitmapFactory.decodeByteArray(decoded, 0, decoded.length);
                holder.imgFoto.setImageBitmap(bmp);
            } catch (Exception e) { e.printStackTrace(); }
        }

        // Evento Clic para Detalle
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetailActivity.class);
            intent.putExtra("nombre", equipo.getNombre());
            intent.putExtra("info1", equipo.getPais_origen() + " - Fundado en " + equipo.getAnyo_fundacion());
            intent.putExtra("info2", "Estadio: " + equipo.getEstadio() + "\n\n" + equipo.getDescripcion());
            intent.putExtra("imagen", equipo.getImagen());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return listaEquipos.size(); }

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