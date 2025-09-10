package com.example.fleetmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fleetmanagement.models.MakePojo;

public interface MakeRepository extends JpaRepository<MakePojo, Integer> {

}
