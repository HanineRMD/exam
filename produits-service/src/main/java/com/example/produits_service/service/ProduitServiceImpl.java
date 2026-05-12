package com.example.produits_service.service;

import com.example.produits_service.entity.Produit;
import com.example.produits_service.repository.ProduitRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProduitServiceImpl implements ProduitService {

    private final ProduitRepository produitRepository;

    // Constructeur explicite
    public ProduitServiceImpl(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    @Override
    @Cacheable(value = "produits", unless = "#result.isEmpty()")
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    @Override
    @Cacheable(value = "produitsByCategorie", key = "#categorieId")
    public List<Produit> getProduitsByCategorie(Long categorieId) {
        return produitRepository.findByCategorieId(categorieId);
    }

    @Override
    @Cacheable(value = "produit", key = "#id")
    public Optional<Produit> getProduitById(Long id) {
        return produitRepository.findById(id);
    }

    @Override
    @CacheEvict(value = {"produits", "produitsByCategorie"}, allEntries = true)
    public Produit createProduit(Produit produit) {
        return produitRepository.save(produit);
    }
}