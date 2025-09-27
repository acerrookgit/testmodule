package com.example.facturation.services;



import com.example.facturation.entity.FactureVersionEntity;
import com.example.facturation.models.Facture;
import com.example.facturation.repositories.FactureRepository;
import com.example.facturation.repositories.FactureVersionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class FactureService {
    private final FactureRepository factureRepository;
    private final FactureVersionRepository factureVersionRepository;

    public FactureService(FactureRepository factureRepository, FactureVersionRepository factureVersionRepository) {
        this.factureRepository = factureRepository;
        this.factureVersionRepository = factureVersionRepository;
    }

    public List<Facture> getAllFactures() {
        return factureRepository.findAll();
    }

    public Optional<Facture> getFactureById(Long id) {
        return factureRepository.findById(id);
    }

    public Facture creerFacture(Facture facture) {
        return factureRepository.save(facture);
    }

    public FactureE modifierFacture(Long id, Facture factureModifiee) {
        return factureRepository.findById(id).map(facture -> {
            // Sauvegarder l'ancienne version
            FactureVersionEntity version = new FactureVersionEntity();
            version.setNumero(facture.getNumero());
            version.setMontant(facture.getMontant());
            version.setEstPayee(facture.getEstPayee());
            version.setDateModification(LocalDateTime.now());
            version.setFacture(facture);
            factureVersionRepository.save(version);

            // Modifier la facture
            facture.setNumero(factureModifiee.getNumero());
            facture.setMontant(factureModifiee.getMontant());
            facture.setEstPayee(factureModifiee.getEstPayee());

            return factureRepository.save(facture);
        }).orElseThrow(() -> new RuntimeException("Facture non trouvée"));
    }

    public void supprimerFacture(Long id) {
        factureRepository.deleteById(id);
    }
}
