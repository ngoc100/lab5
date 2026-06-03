    package com.example.lab5.utils;


    import jakarta.persistence.EntityManager;
    import jakarta.persistence.EntityManagerFactory;
    import jakarta.persistence.Persistence;

    public class JpaUtils {

        private static EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("PolyOE");

        public static EntityManager getEntityManager() {
            return factory.createEntityManager();
        }

        public static void shutdown() {
            factory.close();
        }
    }