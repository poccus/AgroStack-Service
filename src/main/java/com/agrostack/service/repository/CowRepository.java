package com.agrostack.service.repository;

import com.agrostack.service.entity.Cow;
import com.agrostack.service.entity.Farm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CowRepository extends JpaRepository<Cow, UUID> {
    List<Cow> findByFarm(Farm farm);
    Optional<Cow> findByIdAndFarm(UUID id, Farm farm);
}
