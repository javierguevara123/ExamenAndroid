package com.example.examen01javierguevara;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class SecondActivity extends AppCompatActivity {

    private TextView tvEstado;
    private RecyclerView recyclerViewIndices;
    private Button btnOrdenar, btnSiguiente2;
    private VectorAdapter adapter;
    private ArrayList<Integer> vectorOriginal;
    private ArrayList<Integer> vectorIndices;
    private boolean ordenado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Inicializar vistas
        tvEstado = findViewById(R.id.tvEstado);
        recyclerViewIndices = findViewById(R.id.recyclerViewIndices);
        btnOrdenar = findViewById(R.id.btnOrdenar);
        btnSiguiente2 = findViewById(R.id.btnSiguiente2);

        // Obtener vector original
        vectorOriginal = getIntent().getIntegerArrayListExtra("vectorOriginal");

        // Inicializar vector de índices [0, 1, 2, 3, ...]
        vectorIndices = new ArrayList<>();
        for (int i = 0; i < vectorOriginal.size(); i++) {
            vectorIndices.add(i);
        }

        // Configurar RecyclerView
        recyclerViewIndices.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VectorAdapter(this, vectorIndices, false, vectorOriginal);
        recyclerViewIndices.setAdapter(adapter);

        // Botón Ordenar
        btnOrdenar.setOnClickListener(v -> ordenarIndices());

        // Botón Siguiente
        btnSiguiente2.setOnClickListener(v -> {
            Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);
            intent.putIntegerArrayListExtra("vectorOriginal", vectorOriginal);
            intent.putIntegerArrayListExtra("vectorIndices", vectorIndices);
            startActivity(intent);
        });
    }

    private void ordenarIndices() {
        // Algoritmo de ordenamiento por TRANSPOSICIÓN usando do-while
        int n = vectorIndices.size();
        int i = 0;

        do {
            int j = i;
            do {
                int valorI = vectorOriginal.get(vectorIndices.get(i));
                int valorJ = vectorOriginal.get(vectorIndices.get(j));

                if (Math.abs(valorI) > Math.abs(valorJ)) {
                    int temp = vectorIndices.get(j);
                    vectorIndices.set(j, vectorIndices.get(i));
                    vectorIndices.set(i, temp);
                }


                j++;
            } while (j < n);
            i++;
        } while (i < n);

        ordenado = true;
        tvEstado.setText("Vector de Índices (Ordenado de menor a mayor):");
        adapter.notifyDataSetChanged();
        btnOrdenar.setVisibility(Button.GONE);
        btnSiguiente2.setVisibility(Button.VISIBLE);
    }
}

