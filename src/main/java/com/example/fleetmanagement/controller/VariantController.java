package com.example.fleetmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fleetmanagement.DTO.VariantDto;
import com.example.fleetmanagement.DTO.VariantRequest;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.models.ModelPojo;
import com.example.fleetmanagement.models.VariantPojo;
import com.example.fleetmanagement.service.ModelService;
import com.example.fleetmanagement.service.VariantService;

@RestController
@RequestMapping("/api/v1/variant")
@CrossOrigin(origins = "*")
public class VariantController {

	@Autowired
	VariantService variantService;

	@PostMapping("/addVariant")
	public ResponseEntity<?> addVariant(@RequestBody VariantRequest variantRequest) {
		VariantDto savedFleet;
		try {
			savedFleet = variantService.addVariant(variantRequest);
		} catch (ControllerException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<Exception>(e, HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(savedFleet, HttpStatus.OK);
	}
}
