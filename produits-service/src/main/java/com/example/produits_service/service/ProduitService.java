package com.example.produits_service.service;

import com.example.produits_service.entity.Produit;
import java.util.List;
import java.util.Optional;

public interface ProduitService {
    List<Produit> getAllProduits();
    List<Produit> getProduitsByCategorie(Long categorieId);
    Optional<Produit> getProduitById(Long id);
    Produit createProduit(Produit produit);
}