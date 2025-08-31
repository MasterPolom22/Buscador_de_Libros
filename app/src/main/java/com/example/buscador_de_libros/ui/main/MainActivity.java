package com.example.buscador_de_libros.ui.main;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.buscador_de_libros.R;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.lifecycle.ViewModelProvider;

import com.example.buscador_de_libros.databinding.ActivityMainBinding;
import com.example.buscador_de_libros.ui.detail.DetailActivity;

import java.util.List;


    public class MainActivity extends ComponentActivity {

        private ActivityMainBinding binding;
        private MainViewModel vm;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);

            binding = ActivityMainBinding.inflate(getLayoutInflater());
            setContentView(binding.getRoot());

            vm = new ViewModelProvider(this).get(MainViewModel.class);

            // Observa la lista de títulos y la conecta al AutoComplete
            vm.getTitles().observe(this, this::setupAutoComplete);

            binding.btnBuscar.setOnClickListener(v -> {
                String typed = binding.actvBusqueda.getText().toString();
                Integer id = vm.searchAndSelect(typed);
                if (id != null) {
                    Intent i = new Intent(this, DetailActivity.class);
                    i.putExtra(DetailActivity.EXTRA_BOOK_ID, id);
                    startActivity(i);
                } else {
                    Toast.makeText(this, "No se encontró el libro. Elige un título de la lista.", Toast.LENGTH_SHORT).show();
                }
            });
        }

        private void setupAutoComplete(List<String> titles) {
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this, android.R.layout.simple_dropdown_item_1line, titles);
            binding.actvBusqueda.setAdapter(adapter);
            binding.actvBusqueda.setThreshold(1); // sugiere desde 1 carácter
        }
    }
