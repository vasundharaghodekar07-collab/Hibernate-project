package project.HibernateProject1.DAOimple;






import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import project.HibernateProject1.DAO.UserDAO;
import project.HibernateProject1.entity.User;
import project.HibernateProject1.util.HiberanteUtil;



public class UserDAOImpl implements UserDAO {

    public void register(User user) {
        Session s = HiberanteUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();

        s.save(user);

        tx.commit();
        s.close();
    }

    public User login(String username, String password) {
        Session s = HiberanteUtil.getSessionFactory().openSession();

        Query<User> q = s.createQuery(
                "FROM User WHERE username=:u AND password=:p", User.class);
        q.setParameter("u", username);
        q.setParameter("p", password);

        User user = q.uniqueResult();
        s.close();

        return user;
    }
}