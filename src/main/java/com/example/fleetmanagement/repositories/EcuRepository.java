package com.example.fleetmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fleetmanagement.models.EcuPojo;
import com.example.fleetmanagement.models.MakePojo;

import java.util.List;

public interface EcuRepository extends JpaRepository<EcuPojo, Integer> {

    List<EcuPojo> findBySubSystemIdInEcu(String subSystemId);
}

