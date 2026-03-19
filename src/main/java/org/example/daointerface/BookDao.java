package org.example.daointerface;

import org.example.model.Books;
import java.util.List;

public interface BookDao {
    List<Books> getAllBooks();
    void saveBook(List<Books> books);
    boolean updateBook(Books book, int id);
    boolean deleteBook(int id);
}