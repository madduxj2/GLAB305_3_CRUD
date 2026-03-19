package org.example.runner;

import org.example.controller.BookDaoImpl;
import org.example.daointerface.BookDao;
import org.example.model.Books;

import java.util.ArrayList;

public class AccessBook {

    public static void main(String[] args) {

        BookDao dao = new BookDaoImpl();

        ArrayList<Books> list = new ArrayList<>();
        list.add(new Books(100, "Java Book"));
        list.add(new Books(200, "Python Book"));

        dao.saveBook(list);

        System.out.println("=== BOOKS ===");
        for (Books b : dao.getAllBooks()) {
            System.out.println(b.getIsbn() + " - " + b.getBookName());
        }

        Books update = new Books(999, "Updated Book");
        dao.updateBook(update, 1);

        dao.deleteBook(2);
    }
}