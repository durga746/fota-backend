package com.example.fleetmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fleetmanagement.models.VariantTypePojo;

public interface VariantTypeRepository extends JpaRepository<VariantTypePojo, Integer> {

}
