package com.example.fleetmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fleetmanagement.DTO.VariantTypeDto;
import com.example.fleetmanagement.DTO.VariantTypeRequest;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.service.VariantTypeService;

@RestController
@RequestMapping("/api/v1/variantType")
@CrossOrigin(origins = "*")
public class VariantTypeController {

	@Autowired
	VariantTypeService variantTypeService;

	@PostMapping("/addVariantType")
	public ResponseEntity<?> addVariantType(@RequestBody VariantTypeRequest variantTypeRequest) {
		VariantTypeDto savedFleet;
		try {
			savedFleet = variantTypeService.addVariantType(variantTypeRequest);
		} catch (ControllerException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<Exception>(e, HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(savedFleet, HttpStatus.OK);
	}
}
