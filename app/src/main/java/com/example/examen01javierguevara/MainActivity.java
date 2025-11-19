package com.example.examen01javierguevara;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNumero;
    private Button btnAgregar, btnSiguiente;
    private RecyclerView recyclerView;
    private VectorAdapter adapter;
    private ArrayList<Integer> vectorOriginal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar vistas
        editTextNumero = findViewById(R.id.editTextNumero);
        btnAgregar = findViewById(R.id.btnAgregar);
        btnSiguiente = findViewById(R.id.btnSiguiente);
        recyclerView = findViewById(R.id.recyclerView);

        // Inicializar vector
        vectorOriginal = new ArrayList<>();

        // Configurar RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VectorAdapter(this, vectorOriginal, false, null);
        recyclerView.setAdapter(adapter);

        // Botón Agregar
        btnAgregar.setOnClickListener(v -> agregarNumero());

        // Botón Siguiente
        btnSiguiente.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putIntegerArrayListExtra("vectorOriginal", vectorOriginal);
            startActivity(intent);
        });
    }

    private void agregarNumero() {
        String texto = editTextNumero.getText().toString().trim();

        if (texto.isEmpty()) {
            Toast.makeText(this, "Ingrese un número", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int numero = Integer.parseInt(texto);
            vectorOriginal.add(numero);
            adapter.notifyDataSetChanged();
            editTextNumero.setText("");
            btnSiguiente.setEnabled(true);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingrese un número válido", Toast.LENGTH_SHORT).show();
        }
    }
}