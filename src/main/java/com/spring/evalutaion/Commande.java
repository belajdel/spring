package com.spring.evaluation;

import jakarta.persistence.*;

@Entity
@Table(name = "commande")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String dateCommande;
    private double MontantTotal;

    public Commande() {
    }

    public Commande(Integer id, double MontantTotal, String dateCommande) {
        this.id = id;
        this.MontantTotal = MontantTotal;
        this.dateCommande = dateCommande;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

  

    public String getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(String dateCommande) {
        this.dateCommande = dateCommande;
    }

 
}
