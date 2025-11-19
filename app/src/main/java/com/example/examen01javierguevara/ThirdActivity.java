package com.example.examen01javierguevara;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class ThirdActivity extends AppCompatActivity {

    private TextView tvEstadoFinal, tvDetalle, tvVectorOrdenado;
    private CardView cardVectorOrdenado;
    private RecyclerView recyclerViewFinal;
    private Button btnAceptar, btnVolverInicio;
    private VectorAdapter adapter;
    private ArrayList<Integer> vectorOriginal;
    private ArrayList<Integer> vectorIndices;
    private ArrayList<Integer> vectorIndicesOrdenados;
    private ArrayList<Integer> vectorOrdenado;
    private boolean mostrarOrdenado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        // Inicializar vistas
        tvEstadoFinal = findViewById(R.id.tvEstadoFinal);
        tvDetalle = findViewById(R.id.tvDetalle);
        tvVectorOrdenado = findViewById(R.id.tvVectorOrdenado);
        cardVectorOrdenado = findViewById(R.id.cardVectorOrdenado);
        recyclerViewFinal = findViewById(R.id.recyclerViewFinal);
        btnAceptar = findViewById(R.id.btnAceptar);
        btnVolverInicio = findViewById(R.id.btnVolverInicio);

        // Obtener datos
        vectorOriginal = getIntent().getIntegerArrayListExtra("vectorOriginal");
        vectorIndices = getIntent().getIntegerArrayListExtra("vectorIndices");

        // Crear copia de vectorIndices SIN ordenar para mostrar inicialmente
        vectorIndicesOrdenados = new ArrayList<>(vectorIndices);

        // Configurar RecyclerView inicial (SIN ordenar)
        recyclerViewFinal.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VectorAdapter(this, vectorIndices, false, vectorOriginal);
        recyclerViewFinal.setAdapter(adapter);

        // Botón Aceptar - AHORA ordena los índices
        btnAceptar.setOnClickListener(v -> ordenarYMostrarVector());

        // Botón Volver al Inicio
        btnVolverInicio.setOnClickListener(v -> {
            Intent intent = new Intent(ThirdActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }

    private void ordenarYMostrarVector() {
        // Ordenar el vector de índices usando el algoritmo de transposición
        int n = vectorIndicesOrdenados.size();
        int i = 0;

        do {
            int j = i;
            do {
                // Comparar valores del vector original usando los índices
                if (vectorOriginal.get(vectorIndicesOrdenados.get(i)) >
                        vectorOriginal.get(vectorIndicesOrdenados.get(j))) {
                    // Intercambiar índices (transposición)
                    int temp = vectorIndicesOrdenados.get(j);
                    vectorIndicesOrdenados.set(j, vectorIndicesOrdenados.get(i));
                    vectorIndicesOrdenados.set(i, temp);
                }
                j++;
            } while (j < n);
            i++;
        } while (i < n);

        mostrarOrdenado = true;

        // Crear vector ordenado usando los índices ordenados
        vectorOrdenado = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        for (int k = 0; k < vectorIndicesOrdenados.size(); k++) {
            int valor = vectorOriginal.get(vectorIndicesOrdenados.get(k));
            vectorOrdenado.add(valor);

            if (k > 0) sb.append(", ");
            sb.append(valor);
        }

        // Mostrar en el CardView
        tvVectorOrdenado.setText(sb.toString());
        cardVectorOrdenado.setVisibility(View.VISIBLE);

        // Actualizar textos
        tvEstadoFinal.setText("Vector Ordenado (usando índices):");
        tvDetalle.setText("Detalle:");

        // Actualizar RecyclerView para mostrar valores ordenados
        adapter = new VectorAdapter(this, vectorOrdenado, true, null);
        recyclerViewFinal.setAdapter(adapter);

        // Cambiar botones
        btnAceptar.setVisibility(View.GONE);
        btnVolverInicio.setVisibility(View.VISIBLE);
    }
}