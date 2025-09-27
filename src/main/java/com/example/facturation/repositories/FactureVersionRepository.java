package com.example.facturation.repositories;

import com.example.facturation.entity.FactureVersionEntity;
import com.example.facturation.models.FactureVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FactureVersionRepository extends JpaRepository<FactureVersionEntity, Long> {
    List<FactureVersion> findByFactureId(Long factureId);
}
