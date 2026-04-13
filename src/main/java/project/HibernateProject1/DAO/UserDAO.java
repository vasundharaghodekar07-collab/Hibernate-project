package project.HibernateProject1.DAO;

import java.util.List;

import project.HibernateProject1.entity.User;

public interface UserDAO {
    void register (User user); 
    User login(String username,String password);
    }
