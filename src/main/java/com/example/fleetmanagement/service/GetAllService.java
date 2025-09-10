package com.example.fleetmanagement.service;

import com.example.fleetmanagement.DTO.GetAllDataDto;
import com.example.fleetmanagement.exception.ControllerException;
import com.example.fleetmanagement.models.DataType;
import com.example.fleetmanagement.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

@Service
public class GetAllService {

    @Autowired
    MakeRepository makeRepository;

    @Autowired
    EcuRepository ecuRepository;
    @Autowired
    VariantTypeRepository variantTypeRepository;
    @Autowired
    VariantRepository variantRepository;
    @Autowired
    SystemRepository systemRepository;
    @Autowired
    SubSystemRepository subSystemRepository;
    @Autowired
    ModelRepository modelRepository;
    private final Map<DataType, Function<GetAllDataDto, Object>> dataHandlers = new HashMap<>();

    public GetAllService() {
        dataHandlers.put(DataType.MAKE, dto -> makeRepository.findById(dto.getMakeId()));
        dataHandlers.put(DataType.MODEL, dto -> modelRepository.findById(dto.getModelId()));
        dataHandlers.put(DataType.VARIANT, dto -> variantRepository.findById(dto.getVariantId()));
//        dataHandlers.put(DataType.VARIANT_TYPE, dto -> variantTypeRepository.findById(dto.get()));
        dataHandlers.put(DataType.SYSTEM, dto -> systemRepository.findById(dto.getSystemId()));
        dataHandlers.put(DataType.SUBSYSTEM, dto -> subSystemRepository.findById(dto.getSystemId()));
        dataHandlers.put(DataType.ECU, dto -> ecuRepository.findById(dto.getEcuId()));
//        dataHandlers.put(DataType.ECUS_BY_SUBSYSTEM_ID, dto -> ecuRepository.findBySubSystemId(dto.getSubSystemId()));
//        dataHandlers.put(DataType.ECUS_BY_SYSTEM_ID, dto -> ecuRepository.findBySystemId(dto.getSystemId()));
//        dataHandlers.put(DataType.ECUS_BY_VARIANT_TYPE_ID, dto -> ecuRepository.findByVariantTypeId(dto.getVariantTypeId()));

    }

    public Object GetDynamic(GetAllDataDto dto) {
        Optional<Object> result = Optional.empty();

        if (dto.getMakeId() != -1) {
            result = makeRepository.findById(dto.getMakeId()).map(Optional::ofNullable);
        } else if (dto.getModelId() != -1) {
            result = modelRepository.findById(dto.getModelId()).map(Optional::ofNullable);
        } else if (dto.getVariantId() != -1) {
            result = variantRepository.findById(dto.getVariantId()).map(Optional::ofNullable);
        } else if (dto.getVariantTypeId() != -1) {
            result = variantTypeRepository.findById(dto.getVariantTypeId()).map(Optional::ofNullable);
        } else if (dto.getSystemId() != -1) {
            result = systemRepository.findById(dto.getSystemId()).map(Optional::ofNullable);
        } else if (dto.getSubSystemId() != -1) {
            result = subSystemRepository.findById(dto.getSubSystemId()).map(Optional::ofNullable);
        } else if (dto.getEcuId() != -1) {
            result = ecuRepository.findById(dto.getEcuId()).map(Optional::ofNullable);
        }

        return result.orElse(null);
    }


    public Object getParentDataById(GetAllDataDto dto) {
        try {
            Object object = getDynamic2(dto);
            return mapParentData(object);
        } catch (IllegalArgumentException e) {
            throw new ControllerException("151A", e.getMessage());
        } catch (Exception e) {
            throw new ControllerException("151B", e.getMessage());
        }
    }






    public Object getDynamic2(GetAllDataDto dto) {
        Function<GetAllDataDto, Object> handler = dataHandlers.get(dto.getDatatype());
        return handler != null ? handler.apply(dto) : null;
    }
    }

}



