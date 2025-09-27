package com.example.facturation.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter

public class FactureVersion {


    private String numero;
    private BigDecimal montant;
    private Boolean estPayee;
    private LocalDateTime dateModification;

    private Facture facture;

    // Getters et Setters
}
