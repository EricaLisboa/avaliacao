package edu.ifba;

import java.util.UUID;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        Estadio estadio = new Estadio();
        estadio.setNome("Arena IFBA");

        EntityManagerFactory factory = Persistence.createEntityManagerFactory("mysql");
        EntityManager em = factory.createEntityManager();
		em.getTransaction().begin();
		em.persist(estadio);
		em.getTransaction().commit();
		em.close();

        System.out.println("ID: " + estadio.getId());
        System.out.println("Nome: " + estadio.getNome());

    }
}