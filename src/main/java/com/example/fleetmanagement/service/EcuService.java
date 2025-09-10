package com.example.fleetmanagement.service;

import java.util.Date;
<<<<<<< HEAD
import java.util.List;
=======
>>>>>>> create apis modified
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import com.example.fleetmanagement.DTO.EcuDto;
import com.example.fleetmanagement.DTO.EcuRequestDto;
import com.example.fleetmanagement.DTO.MakeDto;
import com.example.fleetmanagement.DTO.ModelDto;
import com.example.fleetmanagement.DTO.SubSystemDto;
import com.example.fleetmanagement.DTO.SystemDto;
import com.example.fleetmanagement.DTO.VariantDto;
import com.example.fleetmanagement.DTO.VariantTypeDto;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.models.EcuPojo;
import com.example.fleetmanagement.models.MakePojo;
import com.example.fleetmanagement.models.ModelPojo;
import com.example.fleetmanagement.models.SubSystemPojo;
import com.example.fleetmanagement.models.SystemPojo;
import com.example.fleetmanagement.models.VariantPojo;
import com.example.fleetmanagement.models.VariantTypePojo;
import com.example.fleetmanagement.repositories.EcuRepository;
import com.example.fleetmanagement.repositories.MakeRepository;
import com.example.fleetmanagement.repositories.ModelRepository;
import com.example.fleetmanagement.repositories.SubSystemRepository;
import com.example.fleetmanagement.repositories.SystemRepository;
import com.example.fleetmanagement.repositories.VariantRepository;
import com.example.fleetmanagement.repositories.VariantTypeRepository;

@Service
public class EcuService {

	@Autowired
	EcuRepository ecuRepository;

	@Autowired
	SubSystemRepository subSystemRepository;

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

	public EcuDto addEcu(EcuRequestDto ecuRequestDto) {
		try {
			Date currentDate = new Date();
			EcuDto ecuDto = new EcuDto();
			EcuPojo ecuPojo = new EcuPojo();

			ecuPojo.setEcuName(ecuRequestDto.getEcuName());
			ecuPojo.setHardwarePartId(ecuRequestDto.getHardwarePartId());
			ecuPojo.setSupplierName(ecuRequestDto.getSupplierName());
			ecuPojo.setUpdatable(ecuRequestDto.isUpdatable());
			ecuPojo.setRxSwins(ecuRequestDto.getRxSwins());
			ecuPojo.setActive(ecuRequestDto.isActive());
			ecuPojo.getAuditInfoDto().setCreatedAt(currentDate);
			Optional<SubSystemPojo> subsystemOpt = subSystemRepository.findById(ecuRequestDto.getSubSystemIdInEcu());
			if (subsystemOpt.isPresent()) {
				SubSystemPojo subSystemPojo = subsystemOpt.get();
				SystemPojo systemPojo = subSystemPojo.getSbSystemId();
				VariantTypePojo variantTypePojo = systemPojo.getVtSystemId();
				VariantPojo variantPojo = variantTypePojo.getvVariantId();
				ModelPojo modelPojo = variantPojo.getvModelId();
				MakePojo makePojo = modelPojo.getmMakeid();

				ecuPojo.seteSubSystemId(subSystemPojo);
				ecuPojo = ecuRepository.save(ecuPojo);

				ecuDto.setEcuId(ecuPojo.getEcuId());
				ecuDto.setEcuName(ecuPojo.getEcuName());
				ecuDto.setHardwarePartId(ecuPojo.getHardwarePartId());
				ecuDto.setSupplierName(ecuPojo.getSupplierName());
				ecuDto.setUpdatable(ecuPojo.isUpdatable());
				ecuDto.setRxSwins(ecuPojo.getRxSwins());
				ecuDto.setActive(ecuPojo.isActive());

				SubSystemDto subSystemDto = new SubSystemDto();
				subSystemDto.setSubsystemId(subSystemPojo.getSubsystemId());
				subSystemDto.setSubsystemName(subSystemPojo.getSubsystemName());
				subSystemDto.setDescription(subSystemPojo.getDescription());
				subSystemDto.setStatus(subSystemPojo.isStatus());
				subSystemDto.setAuditInfoDto(subSystemPojo.getAuditInfoDto());

				SystemDto systemDto = new SystemDto();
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

				ecuDto.setSubSystemDto(subSystemDto);
				subSystemDto.setSystemDto(systemDto);
				systemDto.setVariantTypeDto(variantTypeDto);
				variantTypeDto.setVariantDto(variantDto);
				variantDto.setModelDto(modelDto);
				modelDto.setmMake(makeDto);

				return ecuDto;
			} else {
				throw new ControllerException("Subsystem not found ", "id :" + ecuRequestDto.getSubSystemIdInEcu());
			}
		} catch (IllegalArgumentException e) {
			throw new ControllerException("103A", e.getMessage());
		} catch (OptimisticLockingFailureException e) {
			throw new ControllerException("103B", e.getMessage());
		} catch (Exception e) {
			throw new ControllerException("103C", e.getMessage());
		}
	}


	public EcuPojo getECU(int ecuId) {
		try {
			Date currentDate = new Date();

			Optional<EcuPojo> savedFleet = ecuRepository.findById(ecuId);
			return savedFleet.get();
		} catch (IllegalArgumentException e) {
			throw new ControllerException("103A", e.getMessage());
		} catch (OptimisticLockingFailureException e) {
			throw new ControllerException("103B", e.getMessage());
		} catch (Exception e) {
			throw new ControllerException("103C", e.getMessage());
		}
	}

	public List<EcuPojo> getECUsbySubSysId(String subSystemId) {
		try{
			return ecuRepository.findBySubSystemIdInEcu(subSystemId);

		}catch (Exception e) {
			throw new ControllerException("103C", e.getMessage());
		}
	}
}
