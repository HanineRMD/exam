package com.exam.avis.controller;

import com.exam.avis.entity.Avis;
import com.exam.avis.service.AvisService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/avis")
@RequiredArgsConstructor
public class AvisController {

    private final AvisService avisService;

    @GetMapping("/{produitId}")
    public ResponseEntity<List<Avis>> getAvisByProduit(@PathVariable Long produitId) {
        return ResponseEntity.ok(avisService.getAvisByProduitId(produitId));
    }

    @PostMapping
    public ResponseEntity<?> createAvis(@RequestBody Avis avis) {
        try {
            Avis savedAvis = avisService.createAvis(avis);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedAvis);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Produit avec ID " + avis.getProduitId() + " non trouvé");
        }
    }
}