package com.example.buscador_de_libros.ui.main;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.buscador_de_libros.data.BookRepository;
import com.example.buscador_de_libros.model.Book;
import java.util.ArrayList;
import java.util.List;

public class MainViewModel extends ViewModel {
    private final BookRepository repo = BookRepository.getInstance();

    private final MutableLiveData<List<String>> titles = new MutableLiveData<>();
    private final MutableLiveData<Integer> selectedBookId = new MutableLiveData<>(null);

    public MainViewModel() {
        // Exponemos SOLO lo que la vista necesita: títulos para el autocompletado
        List<String> list = new ArrayList<>();
        for (Book b : repo.getAll()) list.add(b.getTitle());
        titles.setValue(list);
    }

    public LiveData<List<String>> getTitles() { return titles; }

    public Integer searchAndSelect(String typedTitle) {
        Book found = repo.findByTitle(typedTitle);
        if (found != null) {
            selectedBookId.setValue(found.getId());
            return found.getId();
        }
        return null;
    }
}
