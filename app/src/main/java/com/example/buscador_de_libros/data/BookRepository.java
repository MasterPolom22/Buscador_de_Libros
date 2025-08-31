package com.example.buscador_de_libros.data;




import com.example.buscador_de_libros.model.Book;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    private static BookRepository INSTANCE;
    private final List<Book> books = new ArrayList<>();

    private BookRepository() {
        books.add(new Book(1, "El Hobbit", "J.R.R. Tolkien",
                "Bilbo Bolsón abandona su vida cómoda y descubre el valor, la astucia y un misterioso anillo en un viaje que cambia su destino."));
        books.add(new Book(2, "Cien años de soledad", "Gabriel García Márquez",
                "La saga de los Buendía en Macondo mezcla realismo mágico y memoria para explorar el amor, el poder y el peso del destino."));
        books.add(new Book(3, "Clean Code", "Robert C. Martin",
                "Guía práctica para escribir código legible y mantenible: nombres claros, funciones pequeñas, pruebas, refactorización y disciplina profesional."));
        books.add(new Book(4, "El principito", "Antoine de Saint-Exupéry",
                "Un aviador conoce a un niño de otro planeta; una fábula sobre amistad, responsabilidad y aprender a ver con el corazón."));
        books.add(new Book(5, "1984", "George Orwell",
                "Distopía sobre vigilancia estatal, manipulación del lenguaje y control de la verdad, donde resistir implica conservar la propia mente."));
        books.add(new Book(6, "Don Quijote de la Mancha", "Miguel de Cervantes",
                "Un caballero idealista y su escudero recorren La Mancha entre humor y crítica social, cuestionando límites entre realidad y ficción."));
        books.add(new Book(7, "Fahrenheit 451", "Ray Bradbury",
                "En un mundo que quema libros, un bombero despierta a la curiosidad y descubre el poder liberador de la lectura."));
        books.add(new Book(8, "Orgullo y prejuicio", "Jane Austen",
                "Romance ingenioso que critica normas sociales y muestra el crecimiento de sus protagonistas al superar juicios y malentendidos."));
        books.add(new Book(9, "El nombre del viento", "Patrick Rothfuss",
                "Kvothe narra su vida entre música y magia, construyendo su propio mito con un tono lírico y un mundo detallado."));
        books.add(new Book(10, "La sombra del viento", "Carlos Ruiz Zafón",
                "En la Barcelona de posguerra, un niño halla un libro maldito y se ve envuelto en un misterio de memoria y literatura."));
    }

    public static synchronized BookRepository getInstance() {
        if (INSTANCE == null) INSTANCE = new BookRepository();
        return INSTANCE;
    }

    public List<Book> getAll() { return new ArrayList<>(books); }

    public Book getById(int id) {
        for (Book b : books) if (b.getId() == id) return b;
        return null;
    }

    public Book findByTitle(String title) {
        if (title == null) return null;
        String q = title.trim().toLowerCase();
        for (Book b : books) if (b.getTitle().toLowerCase().equals(q)) return b;
        return null;
    }
}
