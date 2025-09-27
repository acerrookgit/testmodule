package com.example.facturation.entity;

import com.example.facturation.models.Facture;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class FactureVersionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private BigDecimal montant;
    private Boolean estPayee;
    private LocalDateTime dateModification;

    @ManyToOne
    @JoinColumn(name = "facture_id")
    private Facture facture;

    // Getters et Setters
}
