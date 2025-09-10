package com.example.fleetmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fleetmanagement.models.EcuPojo;
import com.example.fleetmanagement.models.SubSystemPojo;

public interface SubSystemRepository extends JpaRepository<SubSystemPojo, Integer> {

}

