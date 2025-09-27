package com.example.facturation.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter


public class Facture {


    private String numero;
    private LocalDate dateEmission;
    private BigDecimal montant;
    private Boolean estPayee = false;

    private Client client;

    private List<FactureDetail> details;

    private List<FactureVersion> versions;

    // Getters et Setters
}
