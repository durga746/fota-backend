package com.example.fleetmanagement.controller;

import com.example.fleetmanagement.DTO.GetAllDataDto;
import com.example.fleetmanagement.service.GetAllService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/get/")
@CrossOrigin(origins = "*")
public class GetController {
    @Autowired
    GetAllService getService;

    @PostMapping("/")
    public Object getControllerDynamic(@RequestBody GetAllDataDto dto  ){
        return  getService.GetDynamic(dto);

    }
}
