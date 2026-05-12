package com.example.produits_service.repository;

import com.example.produits_service.entity.Categorie;
import com.example.produits_service.entity.Produit;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProduitRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ProduitRepository produitRepository;

    @Test
    void findByCategorieId_ShouldReturnProduitsByCategory() {
        Categorie categorie = new Categorie(null, "Tests", null);
        entityManager.persist(categorie);

        Produit produit1 = new Produit(null, "Produit 1", 10.0, 5, categorie);
        Produit produit2 = new Produit(null, "Produit 2", 20.0, 3, categorie);
        entityManager.persist(produit1);
        entityManager.persist(produit2);
        entityManager.flush();

        List<Produit> produits = produitRepository.findByCategorieId(categorie.getId());

        assertThat(produits).hasSize(2);
        assertThat(produits).extracting(Produit::getNom).containsExactly("Produit 1", "Produit 2");
    }
}