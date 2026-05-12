package com.exam.avis.service;

import com.exam.avis.entity.Avis;
import java.util.List;

public interface AvisService {
    List<Avis> getAvisByProduitId(Long produitId);
    Avis createAvis(Avis avis);
    boolean produitExists(Long produitId);
}