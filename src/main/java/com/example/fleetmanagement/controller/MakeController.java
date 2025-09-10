package com.example.fleetmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.models.MakePojo;
import com.example.fleetmanagement.service.MakeService;

@RestController
@RequestMapping("/api/v1/make")
@CrossOrigin(origins = "*")
public class MakeController {

	@Autowired
	MakeService makeService;

	@PostMapping("/addMake")
	public ResponseEntity<?> addMake(@RequestBody MakePojo make) {
		MakePojo savedFleet;
		try {
			savedFleet = makeService.addMake(make);
		} catch (ControllerException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<Exception>(e, HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(savedFleet, HttpStatus.OK);
	}
}
