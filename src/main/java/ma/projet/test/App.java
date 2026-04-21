package ma.projet.test;

import ma.projet.entities.Produit;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.math.BigDecimal;

public class App {
    public static void main(String[] args) {
        // 1. Initialisation de l'EntityManagerFactory
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate-demo");
        EntityManager em = emf.createEntityManager();

        try {
            // 2. Début de la transaction
            em.getTransaction().begin();

            // 3. Création et Persistance d'un produit
            Produit p1 = new Produit("Ordinateur Portable", new BigDecimal("12000.50"));
            em.persist(p1);
            System.out.println("Produit inséré avec succès ! ID: " + p1.getId());

            // 4. Validation de la transaction
            em.getTransaction().commit();

            // 5. Récupération pour vérification
            Produit found = em.find(Produit.class, p1.getId());
            if (found != null) {
                System.out.println("Produit trouvé en base : " + found.getNom() + " - " + found.getPrix() + " DH");
            }

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
