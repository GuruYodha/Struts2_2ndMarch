package com.training.util;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class HibernateUtil {
	private static EntityManagerFactory emf=Persistence.createEntityManagerFactory("soumik");
	
	public static EntityManagerFactory getEmf() {
		return emf;
	}
	
}
