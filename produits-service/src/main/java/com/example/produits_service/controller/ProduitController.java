package com.example.produits_service.controller;

import com.example.produits_service.entity.Produit;
import com.example.produits_service.service.ProduitService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitService produitService;

    // Constructeur explicite
    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping
    public ResponseEntity<List<Produit>> getProduits(
            @RequestParam(required = false) Long categorieId) {
        if (categorieId != null) {
            return ResponseEntity.ok(produitService.getProduitsByCategorie(categorieId));
        }
        return ResponseEntity.ok(produitService.getAllProduits());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produit> getProduitById(@PathVariable Long id) {
        return produitService.getProduitById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Produit> createProduit(@RequestBody Produit produit) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(produitService.createProduit(produit));
    }
}