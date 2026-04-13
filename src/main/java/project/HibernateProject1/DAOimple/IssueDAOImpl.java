package project.HibernateProject1.DAOimple;

import java.util.Date;


import org.hibernate.Session;
import org.hibernate.Transaction;

import project.HibernateProject1.DAO.IssueDAO;
import project.HibernateProject1.entity.Book;
import project.HibernateProject1.entity.Issue;
import project.HibernateProject1.util.HiberanteUtil;





public class IssueDAOImpl implements IssueDAO {

    public void issueBook(Issue issue) {
        Session s = HiberanteUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();

        Book book = s.get(Book.class, issue.getBook().getId());

        if (book != null && book.getAvailable()) {
            issue.setBook(book);
            s.save(issue);

            book.setAvailable(false);
            s.update(book);

            System.out.println("Book Issued Successfully!");
        } else {
            System.out.println("Book not available!");
        }

        tx.commit();
        s.close();
    }

    public void returnBook(int issueId) {
        Session s = HiberanteUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();

        Issue issue = s.get(Issue.class, issueId);

        if (issue != null) {
            issue.setReturnDate(new Date());

            Book book = issue.getBook();
            book.setAvailable(true);

            s.update(issue);
            s.update(book);

            System.out.println("Book Returned Successfully!");
        } else {
            System.out.println("Invalid Issue ID!");
        }

        tx.commit();
        s.close();
    }
}
	

