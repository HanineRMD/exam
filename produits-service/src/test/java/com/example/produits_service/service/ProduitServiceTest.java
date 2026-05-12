package com.example.produits_service.service;

import com.example.produits_service.entity.Produit;
import com.example.produits_service.repository.ProduitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProduitServiceTest {

    @Mock
    private ProduitRepository produitRepository;

    @InjectMocks
    private ProduitServiceImpl produitService;

    private Produit produit;

    @BeforeEach
    void setUp() {
        produit = new Produit(1L, "Test Produit", 99.99, 10, null);
    }

    @Test
    void getAllProduits_ShouldReturnListOfProduits() {
        List<Produit> produits = Arrays.asList(produit);
        when(produitRepository.findAll()).thenReturn(produits);

        List<Produit> result = produitService.getAllProduits();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNom()).isEqualTo("Test Produit");
        verify(produitRepository, times(1)).findAll();
    }

    @Test
    void getProduitById_ShouldReturnProduit() {
        when(produitRepository.findById(1L)).thenReturn(Optional.of(produit));

        Optional<Produit> result = produitService.getProduitById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getNom()).isEqualTo("Test Produit");
    }
}