package com.example.lab5.test;

import com.example.lab5.dao.UserDAO;

public class UserTest {

    public static void main(String[] args) {

        UserDAO dao = new UserDAO();

        System.out.println("===== FIND ALL =====");

        dao.findAll().forEach(u -> {
            System.out.println(
                    u.getFullname()
                    + " - "
                    + u.getEmail());
        });

        System.out.println();

        System.out.println("===== USER FPT =====");

        dao.findFPTUsers().forEach(u -> {
            System.out.println(
                    u.getFullname()
                    + " - "
                    + u.getEmail());
        });
    }
}