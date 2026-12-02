package com.connection;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ConnectionProvider {

	public static SessionFactory factory=null;
	
	public ConnectionProvider() {}
	
	public static SessionFactory getSession()
	{
		if(factory==null)
		{
			Configuration cnf=new Configuration().configure("resources/hibernate-cnf.xml");
			
			factory = cnf.buildSessionFactory();
		}
		
		return factory;
	}
	
}
