package com.example.fleetmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fleetmanagement.DTO.SubSystemDto;
import com.example.fleetmanagement.DTO.SubSystemRequestDto;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.models.SubSystemPojo;
import com.example.fleetmanagement.models.VariantTypePojo;
import com.example.fleetmanagement.service.SubSystemService;
import com.example.fleetmanagement.service.VariantTypeService;

@RestController
@RequestMapping("/api/v1/subsystem")
@CrossOrigin(origins = "*")
public class SubSystemController {

	@Autowired
	SubSystemService subSystemService;

	@PostMapping("/addSubsystem")
	public ResponseEntity<?> addSubSystem(@RequestBody SubSystemRequestDto subSystemRequestDto) {
		SubSystemDto subSystemDto;
		try {
			subSystemDto = subSystemService.addSubSystem(subSystemRequestDto);
		} catch (ControllerException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<Exception>(e, HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(subSystemDto, HttpStatus.OK);
	}
}
