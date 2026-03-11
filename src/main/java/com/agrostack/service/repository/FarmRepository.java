package com.agrostack.service.repository;

import com.agrostack.service.entity.Farm;
import com.agrostack.service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FarmRepository extends JpaRepository<Farm, UUID> {
    List<Farm> findByAdmin(User admin);
}
