package com.spring.evaluation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class FactureService {

    @Autowired
    private FactureRepository factureRepository;

    @Autowired
    private ProduitRepository produitRepository;

    public List<Facture> getAllFactures() {
        return factureRepository.findAll();
    }

    public Facture getFacture(Integer id) {
        return factureRepository.findById(id).orElse(null);
    }

    @Transactional
    public Facture createFacture(Facture facture) {
        if (facture.getLigneFactures() != null) {
            facture.getLigneFactures().forEach(line -> {
                line.setFacture(facture);
                
                if (line.getProduit() != null && line.getProduit().getId() != null) {
                    Produit produit = produitRepository.findById(line.getProduit().getId()).orElse(null);
                    if (produit != null) {
                        int quantiteVendue = line.getQuantite() != null ? line.getQuantite() : 0;
                        int stockActuel = produit.getQuantite() != null ? produit.getQuantite() : 0;
                        produit.setQuantite(stockActuel - quantiteVendue);
                        produitRepository.save(produit);
                    }
                }
            });
        }
        return factureRepository.save(facture);
    }

    public Facture updateFacture(Integer id, Facture factureDetails) {
        Facture facture = factureRepository.findById(id).orElse(null);
        if (facture != null) {
            facture.setNumFacture(factureDetails.getNumFacture());
            facture.setDateFacture(factureDetails.getDateFacture());
            facture.setNumClient(factureDetails.getNumClient());
            return factureRepository.save(facture);
        }
        return null;
    }

    public void deleteFacture(Integer id) {
        factureRepository.deleteById(id);
    }
}
