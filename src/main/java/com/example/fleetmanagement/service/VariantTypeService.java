package com.example.fleetmanagement.service;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import com.example.fleetmanagement.DTO.MakeDto;
import com.example.fleetmanagement.DTO.ModelDto;
import com.example.fleetmanagement.DTO.VariantDto;
import com.example.fleetmanagement.DTO.VariantTypeDto;
import com.example.fleetmanagement.DTO.VariantTypeRequest;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.helper.ValidationService;
import com.example.fleetmanagement.models.MakePojo;
import com.example.fleetmanagement.models.ModelPojo;
import com.example.fleetmanagement.models.VariantPojo;
import com.example.fleetmanagement.models.VariantTypePojo;
import com.example.fleetmanagement.repositories.MakeRepository;
import com.example.fleetmanagement.repositories.ModelRepository;
import com.example.fleetmanagement.repositories.VariantRepository;
import com.example.fleetmanagement.repositories.VariantTypeRepository;

@Service
public class VariantTypeService {

	@Autowired
	VariantTypeRepository variantTypeRepository;

	@Autowired
	VariantRepository variantRepository;

	@Autowired
	ModelRepository modelRepository;

	@Autowired
	MakeRepository makeRepository;

	ValidationService validationService = new ValidationService();

	public VariantTypeDto addVariantType(VariantTypeRequest variantTypeRequest) {
		try {
			Date currentDate = new Date();
			VariantTypeDto variantTypeDto = new VariantTypeDto();
			VariantTypePojo variantTypePojo = new VariantTypePojo();

			variantTypePojo.setVariantTypeName(variantTypeRequest.getVariantTypeName());
			variantTypePojo.setDescription(variantTypeRequest.getDescription());
			variantTypePojo.setVariantTypeYear(variantTypeRequest.getVariantTypeYear());
			variantTypePojo.setVariantTypeApprovalStatus(variantTypeRequest.isVariantTypeApprovalStatus());
			variantTypePojo.setVariantTypeApprovalValidity(variantTypeRequest.getVariantTypeApprovalValidity());
			variantTypePojo.setVariantTypeApprovalNumber(variantTypeRequest.getVariantTypeApprovalNumber());
			variantTypePojo.getAuditInfoDto().setCreatedAt(currentDate);
			System.out.println(" currentDate " + currentDate);
			validationService.validateDiscontinuedAndDate(variantTypePojo.getDiscontinued(),
					variantTypePojo.getDiscontinuedDate());

			Optional<VariantPojo> variantOpt = variantRepository
					.findById(variantTypeRequest.getVariantIdToAddVariantType());
			if (variantOpt.isPresent()) {
				VariantPojo variantPojo = variantOpt.get();

				ModelPojo modelPojo = variantPojo.getvModelId();
				variantTypePojo.setvVariantId(variantPojo);

				MakePojo makePojo = modelPojo.getmMakeid();

				variantTypePojo = variantTypeRepository.save(variantTypePojo);

				variantTypeDto.setVariantTypeId(variantTypePojo.getVariantTypeId());
				variantTypeDto.setVariantTypeName(variantTypePojo.getVariantTypeName());
				variantTypeDto.setDescription(variantTypePojo.getDescription());
				variantTypeDto.setVariantTypeYear(variantTypePojo.getVariantTypeYear());
				variantTypeDto.setVariantTypeApprovalStatus(variantTypePojo.isVariantTypeApprovalStatus());
				variantTypeDto.setVariantTypeApprovalValidity(variantTypePojo.getVariantTypeApprovalValidity());
				variantTypeDto.setVariantTypeApprovalNumber(variantTypePojo.getVariantTypeApprovalNumber());
				variantTypeDto.setDiscontinued(variantTypePojo.getDiscontinued());
				variantTypeDto.setDiscontinuedDate(variantTypePojo.getDiscontinuedDate());
				variantTypeDto.setAuditInfoDto(variantTypePojo.getAuditInfoDto());
//				variantTypeDto.getAuditInfoDto().setCreatedAt(variantTypePojo.getAuditInfoDto().getCreatedAt());

				VariantDto variantDto = new VariantDto();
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

				MakeDto makeDto = new MakeDto();
				makeDto.setMakeId(makePojo.getMakeId());
				makeDto.setMakeName(makePojo.getMakeName());
				makeDto.setDescription(makePojo.getDescription());
				makeDto.setMakeYear(makePojo.getMakeYear());
				makeDto.setAuditInfoDto(makePojo.getAuditInfoDto());

				variantTypeDto.setVariantDto(variantDto);
				variantDto.setModelDto(modelDto);
				modelDto.setmMake(makeDto);

				return variantTypeDto;
			} else {
				throw new ControllerException("VariantType not found ",
						"id :" + variantTypeRequest.getVariantIdToAddVariantType());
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
