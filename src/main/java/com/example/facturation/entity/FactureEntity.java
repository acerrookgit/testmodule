package com.example.facturation.entity;

import com.example.facturation.models.Client;
import com.example.facturation.models.FactureDetail;
import com.example.facturation.models.FactureVersion;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity

public class FactureEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private LocalDate dateEmission;
    private BigDecimal montant;
    private Boolean estPayee = false;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL)
    private List<FactureDetail> details;

    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL)
    private List<FactureVersion> versions;

    // Getters et Setters
}
