package com.example.buscador_de_libros.ui.detail;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.lifecycle.ViewModelProvider;

import com.example.buscador_de_libros.databinding.ActivityDetailBinding;
import com.example.buscador_de_libros.model.Book;

import com.example.buscador_de_libros.R;

public class DetailActivity extends ComponentActivity {
    public static final String EXTRA_BOOK_ID = "book_id";

    private ActivityDetailBinding binding;
    private DetailViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        vm = new ViewModelProvider(this).get(DetailViewModel.class);

        int id = getIntent().getIntExtra(EXTRA_BOOK_ID, -1);
        if (id == -1) {
            Toast.makeText(this, "ID de libro no recibido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        vm.getBook().observe(this, this::render);
        vm.loadById(id);
    }

    private void render(Book b) {
        if (b == null) {
            binding.tvTitle.setText("Libro no encontrado");
            return;
        }
        binding.tvTitle.setText(b.getTitle());
        binding.tvAuthor.setText("Autor: " + b.getAuthor());
        binding.tvDescription.setText(b.getDescription());
    }
}