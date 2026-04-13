package project.HibernateProject1.DAO;

import java.util.List;

import project.HibernateProject1.entity.Book;

public interface BookDAO {
    void addBook(Book book);
    Book getBookById(int id);
    List<Book> getAllBooks();
    void updateBook(Book book);
    void deleteBook(int id);
}
