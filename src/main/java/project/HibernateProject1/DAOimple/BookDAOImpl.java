package project.HibernateProject1.DAOimple;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import project.HibernateProject1.DAO.BookDAO;
import project.HibernateProject1.entity.Book;
import project.HibernateProject1.util.HiberanteUtil;



public class BookDAOImpl implements BookDAO {

    public void addBook(Book book) {
        Session session = HiberanteUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(book);

        tx.commit();
        session.close();
    }

    public Book getBookById(int id) {
        Session session = HiberanteUtil.getSessionFactory().openSession();
        Book book = session.get(Book.class, id);
        session.close();
        return book;
    }

    public List<Book> getAllBooks() {
        Session session = HiberanteUtil.getSessionFactory().openSession();
        List<Book> list = session.createQuery("FROM Book", Book.class).list();
        session.close();
        return list;
    }

    public void updateBook(Book book) {
        Session session = HiberanteUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.update(book);

        tx.commit();
        session.close();
    }

    public void deleteBook(int id) {
        Session session = HiberanteUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Book book = session.get(Book.class, id);
        if (book != null && book.getAvailable() == true) {
            session.delete(book);
        }
        else {
        	System.out.println("book not found!!!");
        }

        tx.commit();
        session.close();
    }
}
