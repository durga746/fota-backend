package com.example.fleetmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fleetmanagement.models.VariantPojo;

public interface VariantRepository extends JpaRepository<VariantPojo, Integer> {

}
