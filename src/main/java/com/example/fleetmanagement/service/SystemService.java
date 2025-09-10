package com.example.fleetmanagement.service;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import com.example.fleetmanagement.DTO.MakeDto;
import com.example.fleetmanagement.DTO.ModelDto;
import com.example.fleetmanagement.DTO.SystemDto;
import com.example.fleetmanagement.DTO.SystemRequestDto;
import com.example.fleetmanagement.DTO.VariantDto;
import com.example.fleetmanagement.DTO.VariantTypeDto;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.models.MakePojo;
import com.example.fleetmanagement.models.ModelPojo;
import com.example.fleetmanagement.models.SystemPojo;
import com.example.fleetmanagement.models.VariantPojo;
import com.example.fleetmanagement.models.VariantTypePojo;
import com.example.fleetmanagement.repositories.MakeRepository;
import com.example.fleetmanagement.repositories.ModelRepository;
import com.example.fleetmanagement.repositories.SystemRepository;
import com.example.fleetmanagement.repositories.VariantRepository;
import com.example.fleetmanagement.repositories.VariantTypeRepository;

@Service
public class SystemService {

	@Autowired
	SystemRepository systemRepository;

	@Autowired
	VariantTypeRepository variantTypeRepository;

	@Autowired
	VariantRepository variantRepository;

	@Autowired
	ModelRepository modelRepository;

	@Autowired
	MakeRepository makeRepository;

	public SystemDto addSystem(SystemRequestDto systemRequestDto) {
		try {
			Date currentDate = new Date();
			SystemPojo systemPojo = new SystemPojo();
			SystemDto systemDto = new SystemDto();

			systemPojo.setSystemName(systemRequestDto.getSystemName());
			systemPojo.setDescription(systemRequestDto.getDescription());
			systemPojo.setStatus(systemRequestDto.isStatus());
			systemPojo.getAuditInfoDto().setCreatedAt(currentDate);

			Optional<VariantTypePojo> variantOpt = variantTypeRepository
					.findById(systemRequestDto.getVariantTypeIdInSystems());
			if (variantOpt.isPresent()) {
				VariantTypePojo variantTypePojo = variantOpt.get();
				VariantPojo variantPojo = variantTypePojo.getvVariantId();
				ModelPojo modelPojo = variantPojo.getvModelId();
				MakePojo makePojo = modelPojo.getmMakeid();
				
				systemPojo.setVtSystemId(variantTypePojo);

				

				systemPojo = systemRepository.save(systemPojo);

				systemDto.setSystemId(systemPojo.getSystemId());
				systemDto.setSystemName(systemPojo.getSystemName());
				systemDto.setDescription(systemPojo.getDescription());
				systemDto.setStatus(systemPojo.isStatus());
				systemDto.setAuditInfoDto(systemPojo.getAuditInfoDto());

				VariantTypeDto variantTypeDto = new VariantTypeDto();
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

				systemDto.setVariantTypeDto(variantTypeDto);
				variantTypeDto.setVariantDto(variantDto);
				variantDto.setModelDto(modelDto);
				modelDto.setmMake(makeDto);
				
				return systemDto;
			} else {
				throw new ControllerException("VariantType not found ",
						"id :" + systemRequestDto.getVariantTypeIdInSystems());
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
