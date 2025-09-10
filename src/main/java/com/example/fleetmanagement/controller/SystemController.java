package com.example.fleetmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fleetmanagement.DTO.SystemDto;
import com.example.fleetmanagement.DTO.SystemRequestDto;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.service.SystemService;

@RestController
@RequestMapping("/api/v1/system")
@CrossOrigin(origins = "*")
public class SystemController {

	@Autowired
	SystemService systemService;

	@PostMapping("/addSystem")
	public ResponseEntity<?> addSystem(@RequestBody SystemRequestDto systemRequestDto) {
		SystemDto systemDto;
		try {
			systemDto = systemService.addSystem(systemRequestDto);
		} catch (ControllerException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<Exception>(e, HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(systemDto, HttpStatus.OK);
	}
}
