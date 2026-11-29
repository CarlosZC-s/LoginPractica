package com.example.loginpractica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class Adaptador extends RecyclerView.Adapter<Adaptador.ViewHolder> {

    private final List<Articulo> listaArticulos;

    public Adaptador(List<Articulo> listaArticulos) {
        this.listaArticulos = listaArticulos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Articulo articulo = listaArticulos.get(position);
        holder.tvId.setText("ID: " + articulo.getId());
        holder.tvNombre.setText(articulo.getNombre());
        holder.tvCosto.setText("Costo: $" + articulo.getCosto());
        holder.tvFecha.setText("Fecha: " + articulo.getFecha());
    }

    @Override
    public int getItemCount() {
        return listaArticulos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvId, tvNombre, tvCosto, tvFecha;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.tvItemId);
            tvNombre = itemView.findViewById(R.id.tvItemNombre);
            tvCosto = itemView.findViewById(R.id.tvItemCosto);
            tvFecha = itemView.findViewById(R.id.tvItemFecha);
        }
    }
}