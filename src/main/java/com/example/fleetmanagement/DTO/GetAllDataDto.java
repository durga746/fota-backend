package com.example.fleetmanagement.DTO;

import com.example.fleetmanagement.models.DataType;
import org.springframework.lang.Nullable;

public class GetAllDataDto {

    @Nullable
    private int makeId =-1;

    @Nullable
    private int modelId =-1;

    @Nullable
    private int variantId =-1;

    @Nullable
    private int variantTypeId =-1;

    @Nullable
    private int systemId =-1;

    @Nullable
    private int subSystemId =-1;

    @Nullable
    private int ecuId =-1;

    @Nullable
    public int getMakeId() {
        return makeId;
    }

    public DataType getDatatype() {
        return datatype;
    }

    public void setDatatype(DataType datatype) {
        this.datatype = datatype;
    }

    public DataType datatype;

    public void setMakeId(@Nullable int makeId) {
        this.makeId = makeId;
    }

    @Nullable
    public int getModelId() {
        return modelId;
    }

    public void setModelId(@Nullable int modelId) {
        this.modelId = modelId;
    }

    @Nullable
    public int getVariantId() {
        return variantId;
    }

    public void setVariantId(@Nullable int variantId) {
        this.variantId = variantId;
    }

    @Nullable
    public int getVariantTypeId() {
        return variantTypeId;
    }

    public void setVariantTypeId(@Nullable int variantTypeId) {
        this.variantTypeId = variantTypeId;
    }

    @Nullable
    public int getSystemId() {
        return systemId;
    }

    public void setSystemId(@Nullable int systemId) {
        this.systemId = systemId;
    }

    @Nullable
    public int getSubSystemId() {
        return subSystemId;
    }

    public void setSubSystemId(@Nullable int subSystemId) {
        this.subSystemId = subSystemId;
    }

    @Nullable
    public int getEcuId() {
        return ecuId;
    }

    public void setEcuId(@Nullable int ecuId) {
        this.ecuId = ecuId;
    }


}
