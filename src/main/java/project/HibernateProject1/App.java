package project.HibernateProject1;

import java.util.Scanner;

import project.HibernateProject1.DAO.BookDAO;
import project.HibernateProject1.DAO.IssueDAO;
import project.HibernateProject1.DAO.UserDAO;
import project.HibernateProject1.DAOimple.BookDAOImpl;
import project.HibernateProject1.DAOimple.IssueDAOImpl;
import project.HibernateProject1.DAOimple.UserDAOImpl;
import project.HibernateProject1.entity.Book;
import project.HibernateProject1.entity.Issue;
import project.HibernateProject1.entity.User;

import java.util.List;

import java.util.*;




public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAOImpl();
        BookDAO bookDAO = new BookDAOImpl();
        IssueDAO issueDAO = new IssueDAOImpl();

        while (true) {

            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                //  REGISTER
                case 1:
                    User newUser = new User();

                    System.out.print("Enter Username: ");
                    newUser.setUsername(sc.next());

                    System.out.print("Enter Password: ");
                    newUser.setPassword(sc.next());

                    System.out.print("Enter Role (ADMIN/USER): ");
                    newUser.setRole(sc.next().toUpperCase());

                    userDAO.register(newUser);
                    System.out.println("User Registered Successfully!");
                    break;

                //  LOGIN
                case 2:
                    System.out.print("Enter Username: ");
                    String username = sc.next();

                    System.out.print("Enter Password: ");
                    String password = sc.next();

                    User user = userDAO.login(username, password);

                    if (user != null) {

                        //  ADMIN MENU
                        if (user.getRole().equalsIgnoreCase("ADMIN")) {
                            while (true) {
                                System.out.println("\n--- ADMIN MENU ---");
                                System.out.println("1. Add Book");
                                System.out.println("2. View Books");
                                System.out.println("3. Delete Book");
                                System.out.println("4. Logout");

                                int ch = sc.nextInt();

                                if (ch == 1) {
                                    Book b = new Book();
                                    System.out.print("Title: ");
                                    b.setTitle(sc.next());
                                    System.out.print("Author: ");
                                    b.setAuthor(sc.next());
                                    b.setAvailable(true);

                                    bookDAO.addBook(b);
                                    System.out.println("Book Added Successfully!");
                                }

                                else if (ch == 2) {
                                    List<Book> books = bookDAO.getAllBooks();
                                    for (Book b : books) {
                                        System.out.println(b.getId() + " | " + b.getTitle()
                                                + " | " + (b.getAvailable() ? "Available" : "Issued"));
                                    }
                                }

                                else if (ch == 3) {
                                    System.out.print("Enter Book ID: ");
                                    int id = sc.nextInt();
                                    bookDAO.deleteBook(id);
                                    System.out.println("Book Deleted!");
                                }

                                else if (ch == 4) {
                                    System.out.println("Logout Successful!");
                                    break;
                                }

                                else {
                                    System.out.println("Invalid Choice!");
                                }
                            }
                        }

                        //  USER MENU
                        else {
                            while (true) {
                                System.out.println("\n--- USER MENU ---");
                                System.out.println("1. View Books");
                                System.out.println("2. Issue Book");
                                System.out.println("3. Return Book");
                                System.out.println("4. Logout");

                                int ch = sc.nextInt();

                                if (ch == 1) {
                                    List<Book> books = bookDAO.getAllBooks();
                                    for (Book b : books) {
                                        System.out.println(b.getId() + " | " + b.getTitle()
                                                + " | " + (b.getAvailable() ? "Available" : "Issued"));
                                    }
                                }

                                else if (ch == 2) {
                                    Issue issue = new Issue();

                                    System.out.print("Enter Book ID: ");
                                    int bookId = sc.nextInt();

                                    Book book = new Book();
                                    book.setId(bookId);

                                    issue.setBook(book);
                                    issue.setUser(user);
                                    issue.setIssueDate(new Date());

                                    issueDAO.issueBook(issue);
                                }

                                else if (ch == 3) {
                                    System.out.print("Enter Issue ID: ");
                                    int issueId = sc.nextInt();
                                    issueDAO.returnBook(issueId);
                                }

                                else if (ch == 4) {
                                    System.out.println("Logout Successful!");
                                    break;
                                }

                                else {
                                    System.out.println("Invalid Choice!");
                                }
                            }
                        }

                    } else {
                        System.out.println("Invalid Login!");
                    }
                    break;

                //  EXIT
                case 3:
                    System.out.println("Thank you! Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

}

