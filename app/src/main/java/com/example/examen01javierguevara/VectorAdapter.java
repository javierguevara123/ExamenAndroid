package com.example.examen01javierguevara;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class VectorAdapter extends RecyclerView.Adapter<VectorAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Integer> datos;
    private boolean esOrdenado;
    private ArrayList<Integer> vectorOriginal;

    public VectorAdapter(Context context, ArrayList<Integer> datos, boolean esOrdenado, ArrayList<Integer> vectorOriginal) {
        this.context = context;
        this.datos = datos;
        this.esOrdenado = esOrdenado;
        this.vectorOriginal = vectorOriginal;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_vector, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        int valor = datos.get(position);

        holder.tvIndice.setText(String.valueOf(position));

        if (esOrdenado) {
            // Para vector ordenado (muestra el valor)
            holder.tvTitulo.setText("Valor: " + valor);
            holder.tvSubtitulo.setText("Apunta al valor: " + valor);
            holder.layoutItem.setBackgroundColor(Color.parseColor("#E8F5E9"));
        } else if (vectorOriginal != null) {
            // Para vector de índices
            int valorApuntado = vectorOriginal.get(valor);
            holder.tvTitulo.setText("Índice: " + valor);
            holder.tvSubtitulo.setText("Apunta al valor: " + valorApuntado);
            holder.layoutItem.setBackgroundColor(Color.parseColor("#E3F2FD"));
        } else {
            // Para vector original
            holder.tvTitulo.setText("Valor: " + valor);
            holder.tvSubtitulo.setText("");
            holder.layoutItem.setBackgroundColor(Color.parseColor("#E3F2FD"));
        }
    }

    @Override
    public int getItemCount() {
        return datos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvIndice, tvTitulo, tvSubtitulo;
        LinearLayout layoutItem;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvIndice = itemView.findViewById(R.id.tvIndice);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvSubtitulo = itemView.findViewById(R.id.tvSubtitulo);
            layoutItem = itemView.findViewById(R.id.layoutItem);
        }
    }
}