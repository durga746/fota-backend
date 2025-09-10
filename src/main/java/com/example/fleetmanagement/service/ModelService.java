package com.example.fleetmanagement.service;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import com.example.fleetmanagement.DTO.MakeDto;
import com.example.fleetmanagement.DTO.ModelDto;
import com.example.fleetmanagement.DTO.ModelRequestDto;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.helper.ValidationService;
import com.example.fleetmanagement.models.MakePojo;
import com.example.fleetmanagement.models.ModelPojo;
import com.example.fleetmanagement.repositories.MakeRepository;
import com.example.fleetmanagement.repositories.ModelRepository;

@Service
public class ModelService {

	@Autowired
	ModelRepository modelRepository;

	@Autowired
	MakeRepository makeRepository;

	ValidationService validationService = new ValidationService();

	public ModelDto addModel(ModelRequestDto modelRequest) {
		try {
			Date currentDate = new Date();
			ModelDto modelDto = new ModelDto();
			ModelPojo modelPojo = new ModelPojo();

			modelPojo.setModelName(modelRequest.getModelName());
			modelPojo.setDescription(modelRequest.getDescription());
			modelPojo.setModelYear(modelRequest.getModelYear());
			modelPojo.getAuditInfoDto().setCreatedAt(currentDate);

            validationService.validateDiscontinuedAndDate(modelPojo.getDiscontinued(), modelPojo.getDiscontinuedDate());

			Optional<MakePojo> make = makeRepository.findById(modelRequest.getMakeIdToAddModel());
			MakePojo makePojo = make.get();
			modelPojo.setmMakeid(makePojo);

			modelPojo = modelRepository.save(modelPojo);

			modelDto.setModelId(modelPojo.getModelId());
			modelDto.setModelName(modelPojo.getModelName());
			modelDto.setDescription(modelPojo.getDescription());
			modelDto.setModelYear(modelPojo.getModelYear());
			modelDto.setDiscontinued(modelPojo.getDiscontinued());
			modelDto.setDiscontinuedDate(modelPojo.getDiscontinuedDate());
			modelDto.setAuditInfoDto(modelPojo.getAuditInfoDto());

			// Create and populate a MakeDto
			MakeDto makeDto = new MakeDto();
			makeDto.setMakeId(makePojo.getMakeId());
			makeDto.setMakeName(makePojo.getMakeName());
			makeDto.setDescription(makePojo.getDescription());
			makeDto.setMakeYear(makePojo.getMakeYear());
			makeDto.setAuditInfoDto(makePojo.getAuditInfoDto());
			
			modelDto.setmMake(makeDto);

			return modelDto;
		} catch (IllegalArgumentException e) {
			throw new ControllerException("103A", e.getMessage());
		} catch (OptimisticLockingFailureException e) {
			throw new ControllerException("103B", e.getMessage());
		} catch (ControllerException e) {
			throw new ControllerException(e.getErrorCode(), e.getErrorMessage());
		}
		catch (Exception e) {
			throw new ControllerException("103D", e.getMessage());
		}
	}
}
