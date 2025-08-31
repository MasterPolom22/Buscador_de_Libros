package com.example.buscador_de_libros.ui.detail;



import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.buscador_de_libros.data.BookRepository;
import com.example.buscador_de_libros.model.Book;

public class DetailViewModel extends ViewModel {
    private final BookRepository repo = BookRepository.getInstance();
    private final MutableLiveData<Book> book = new MutableLiveData<>();

    public LiveData<Book> getBook() { return book; }

    public void loadById(int id) {
        book.setValue(repo.getById(id));
    }
}
