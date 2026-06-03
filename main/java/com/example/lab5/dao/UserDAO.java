

package com.example.lab5.dao;

import java.util.List;

import com.example.lab5.entity.User;
import com.example.lab5.utils.JpaUtils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

public class UserDAO {

    private EntityManager em = JpaUtils.getEntityManager();

    // Lấy tất cả User
    public List<User> findAll() {

    String jpql = "SELECT u FROM User u";

    TypedQuery<User> query =
            em.createQuery(jpql, User.class);

    List<User> list = query.getResultList();

    System.out.println("Tong User = " + list.size());

    for(User u : list){
        System.out.println(
            u.getId() + " - " +
            u.getFullname());
    }

    return list;
}

    // Tìm theo ID
    public User findById(String id) {

        return em.find(User.class, id);
    }

    // Thêm User
    public void create(User user) {

        try {

            em.getTransaction().begin();

            em.persist(user);

            em.getTransaction().commit();

            System.out.println("Them thanh cong!");

        } catch (Exception e) {

            em.getTransaction().rollback();

            e.printStackTrace();
        }
    }

    // Cập nhật User
    public void update(User user) {

        try {

            em.getTransaction().begin();

            em.merge(user);

            em.getTransaction().commit();

            System.out.println("Cap nhat thanh cong!");

        } catch (Exception e) {

            em.getTransaction().rollback();

            e.printStackTrace();
        }
    }

    // Xóa User
    public void delete(String id) {

        try {

            User user = em.find(User.class, id);

            if (user != null) {

                em.getTransaction().begin();

                em.remove(user);

                em.getTransaction().commit();

                System.out.println("Xoa thanh cong!");
            }

        } catch (Exception e) {

            em.getTransaction().rollback();

            e.printStackTrace();
        }
    }

    // Tìm User FPT
    public List<User> findFPTUsers() {

        String jpql =
                "SELECT u FROM User u " +
                "WHERE u.email LIKE :search " +
                "AND u.admin = :role";

        TypedQuery<User> query =
                em.createQuery(jpql, User.class);

        query.setParameter("search",
                "%@fpt.edu.vn");

        query.setParameter("role",
                false);

        return query.getResultList();
    }

    // Đóng EntityManager
    public void close() {

        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}