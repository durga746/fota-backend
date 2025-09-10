package com.example.fleetmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fleetmanagement.models.ModelPojo;

public interface ModelRepository extends JpaRepository<ModelPojo, Integer> {


}
