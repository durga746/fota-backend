package com.example.fleetmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fleetmanagement.models.SubSystemPojo;
import com.example.fleetmanagement.models.SystemPojo;

public interface SystemRepository extends JpaRepository<SystemPojo, Integer> {

}

