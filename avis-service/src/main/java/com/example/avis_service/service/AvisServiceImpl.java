package com.exam.avis.service;

import com.exam.avis.client.ProduitClient;
import com.exam.avis.entity.Avis;
import com.exam.avis.repository.AvisRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvisServiceImpl implements AvisService {

    private final AvisRepository avisRepository;
    private final ProduitClient produitClient;

    @Override
    public List<Avis> getAvisByProduitId(Long produitId) {
        return avisRepository.findByProduitId(produitId);
    }

    @Override
    public Avis createAvis(Avis avis) {
        if (!produitExists(avis.getProduitId())) {
            throw new RuntimeException("Produit non trouvé");
        }
        return avisRepository.save(avis);
    }

    @Override
    public boolean produitExists(Long produitId) {
        try {
            produitClient.getProduitById(produitId);
            return true;
        } catch (FeignException.NotFound e) {
            return false;
        }
    }
}