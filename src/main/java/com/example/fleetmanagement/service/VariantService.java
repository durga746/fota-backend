package com.example.fleetmanagement.service;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import com.example.fleetmanagement.DTO.MakeDto;
import com.example.fleetmanagement.DTO.ModelDto;
import com.example.fleetmanagement.DTO.VariantDto;
import com.example.fleetmanagement.DTO.VariantRequest;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.helper.ValidationService;
import com.example.fleetmanagement.models.MakePojo;
import com.example.fleetmanagement.models.ModelPojo;
import com.example.fleetmanagement.models.VariantPojo;
import com.example.fleetmanagement.repositories.MakeRepository;
import com.example.fleetmanagement.repositories.ModelRepository;
import com.example.fleetmanagement.repositories.VariantRepository;

@Service
public class VariantService {

	@Autowired
	VariantRepository variantRepository;

	@Autowired
	ModelRepository modelRepository;

	@Autowired
	MakeRepository makeRepository;

	ValidationService validationService = new ValidationService();

	public VariantDto addVariant(VariantRequest variantRequest) {
		try {
			Date currentDate = new Date();
			VariantDto variantDto = new VariantDto();
			VariantPojo variantPojo = new VariantPojo();

			variantPojo.setVariantName(variantRequest.getVariantName());
			variantPojo.setDescription(variantRequest.getDescription());
			variantPojo.setVariantYear(variantRequest.getVariantYear());
			variantPojo.getAuditInfoDto().setCreatedAt(currentDate);

			validationService.validateDiscontinuedAndDate(variantPojo.getDiscontinued(),
					variantPojo.getDiscontinuedDate());

			Optional<ModelPojo> modelOpt = modelRepository.findById(variantRequest.getModelIdToAddVariant());
			if (modelOpt.isPresent()) {
				ModelPojo modelPojo = modelOpt.get();

				MakePojo makePojo = modelPojo.getmMakeid();
				variantPojo.setvModelId(modelPojo);

				variantPojo = variantRepository.save(variantPojo);

				MakeDto makeDto = new MakeDto();
				makeDto.setMakeId(makePojo.getMakeId());
				makeDto.setMakeName(makePojo.getMakeName());
				makeDto.setDescription(makePojo.getDescription());
				makeDto.setMakeYear(makePojo.getMakeYear());
				makeDto.setAuditInfoDto(makePojo.getAuditInfoDto());


				variantDto.setVariantId(variantPojo.getVariantId());
				variantDto.setVariantName(variantPojo.getVariantName());
				variantDto.setDescription(variantPojo.getDescription());
				variantDto.setVariantYear(variantPojo.getVariantYear());
				variantDto.setDiscontinued(variantPojo.getDiscontinued());
				variantDto.setDiscontinuedDate(variantPojo.getDiscontinuedDate());
				variantDto.setAuditInfoDto(variantPojo.getAuditInfoDto());

				ModelDto modelDto = new ModelDto();
				modelDto.setModelId(modelPojo.getModelId());
				modelDto.setModelName(modelPojo.getModelName());
				modelDto.setDescription(modelPojo.getDescription());
				modelDto.setModelYear(modelPojo.getModelYear());
				modelDto.setDiscontinued(modelPojo.getDiscontinued());
				modelDto.setDiscontinuedDate(modelPojo.getDiscontinuedDate());
				modelDto.setAuditInfoDto(modelPojo.getAuditInfoDto());

				variantDto.setModelDto(modelDto);
				modelDto.setmMake(makeDto);
				
				return variantDto;
			} else {
				// Handle the case where the Model with the given modelIdToAddVariant is not
				// found
				throw new ControllerException("Variant not found ", "id :" + variantRequest.getModelIdToAddVariant());
			}
		} catch (IllegalArgumentException e) {
			throw new ControllerException("103A", e.getMessage());
		} catch (OptimisticLockingFailureException e) {
			throw new ControllerException("103B", e.getMessage());
		} catch (Exception e) {
			throw new ControllerException("103C", e.getMessage());
		}
	}
}