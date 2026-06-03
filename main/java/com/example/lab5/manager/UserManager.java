package com.example.lab5.manager;

import java.util.List;

import com.example.lab5.entity.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class UserManager {

    EntityManagerFactory factory =
            Persistence.createEntityManagerFactory("PolyOE");

    EntityManager em =
            factory.createEntityManager();

    public void findAll() {

        String jpql = "SELECT u FROM User u";

        TypedQuery<User> query =
                em.createQuery(jpql, User.class);

        List<User> list = query.getResultList();

        list.forEach(user -> {
            System.out.println(
                    user.getFullname()
                    + " - "
                    + user.getAdmin());
        });
    }

    public void findById(String id) {

        User user = em.find(User.class, id);

        if(user != null){
            System.out.println(user.getFullname());
        }
    }

    public void create(User user) {

        try {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        }
    }

    public void update(User user) {

        try {
            em.getTransaction().begin();
            em.merge(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        }
    }

    public void deleteById(String id) {

        User user = em.find(User.class, id);

        try {
            em.getTransaction().begin();
            em.remove(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        }
    }
}