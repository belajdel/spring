package com.spring.evaluation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    @Query("SELECT SUM(p.prix * p.quantite) FROM Produit p")
    Integer getValeurStock();

    List<Produit> findByDesignation(String designation);

    List<Produit> countByPrixGreaterThan(Integer seuil);
}

