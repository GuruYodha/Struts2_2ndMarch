package com.training.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

import com.training.model.User;
import com.training.util.HibernateUtil;

public class UserDAO {

    public User validateUser(String username, String password) {

        EntityManagerFactory emf = HibernateUtil.getEmf();
        EntityManager em = emf.createEntityManager();

        try {
            String jpql = "SELECT u FROM User u WHERE u.username = :uname AND u.password = :pwd";

            User user = em.createQuery(jpql, User.class)
                    .setParameter("uname", username)
                    .setParameter("pwd", password)
                    .getSingleResult();

            return user;

        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
}