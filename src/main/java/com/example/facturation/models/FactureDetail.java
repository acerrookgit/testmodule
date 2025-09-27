package com.example.facturation.models;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class FactureDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private Integer quantite;
    private BigDecimal prixUnitaire;

    @ManyToOne
    @JoinColumn(name = "facture_id")
    private Facture facture;

    // Getters et Setters
}
