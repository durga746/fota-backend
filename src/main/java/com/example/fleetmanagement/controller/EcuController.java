package com.example.fleetmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.fleetmanagement.DTO.EcuDto;
import com.example.fleetmanagement.DTO.EcuRequestDto;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.models.EcuPojo;
import com.example.fleetmanagement.models.VariantTypePojo;
import com.example.fleetmanagement.service.EcuService;
import com.example.fleetmanagement.service.VariantTypeService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/ecu")
@CrossOrigin(origins = "*")
public class EcuController {

	@Autowired
	EcuService ecuService;

	@PostMapping("/addEcu")
	public ResponseEntity<?> addEcu(@RequestBody EcuRequestDto ecuRequestDto) {
		EcuDto ecuDto;
		try {
			ecuDto = ecuService.addEcu(ecuRequestDto);
		} catch (ControllerException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<Exception>(e, HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(ecuDto, HttpStatus.OK);
	}

	@GetMapping("/getEcu")
	public ResponseEntity<?> getECU(@RequestParam int ecuId) {

		EcuPojo savedFleet;
		try {
			savedFleet = ecuService.getECU(ecuId);
		} catch (ControllerException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<Exception>(e, HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(savedFleet, HttpStatus.OK);
	}

	@GetMapping("/getEcuList")
	public ResponseEntity<?> getECUList(@RequestParam String subSystemId) {

		List<EcuPojo> ecuList = null;
		try {
			 ecuList= ecuService.getECUsbySubSysId(subSystemId);
		} catch (ControllerException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<Exception>(e, HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(ecuList, HttpStatus.OK);
	}
}

