package project.HibernateProject1.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HiberanteUtil {
	private static final SessionFactory sessionfactory =
			new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	
	public static SessionFactory getSessionFactory() {
		return sessionfactory;
	}
	
	

}
