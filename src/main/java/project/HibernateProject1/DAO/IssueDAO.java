package project.HibernateProject1.DAO;

import java.util.List;

import project.HibernateProject1.entity.Issue;

public interface IssueDAO {
    void issueBook(Issue issue);
    void returnBook(int issueId);
   
}