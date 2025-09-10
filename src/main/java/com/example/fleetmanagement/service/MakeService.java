package com.example.fleetmanagement.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.models.MakePojo;
import com.example.fleetmanagement.repositories.MakeRepository;

@Service
public class MakeService {

	@Autowired
	MakeRepository makeRepository;

	public MakePojo addMake(MakePojo make) {
		try {
			Date currentDate = new Date();
			make.getAuditInfoDto().setCreatedAt(currentDate);
			MakePojo savedFleet = makeRepository.save(make);
			return savedFleet;
		} catch (IllegalArgumentException e) {
			throw new ControllerException("103A", e.getMessage());
		} catch (OptimisticLockingFailureException e) {
			throw new ControllerException("103B", e.getMessage());
		} catch (Exception e) {
			throw new ControllerException("103C", e.getMessage());
		}
	}
}
