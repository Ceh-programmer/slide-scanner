package com.techelevator.model;

import java.math.BigDecimal;

public class StainType {
    private int stainTypeId;
    private String name;
    private String description;
    private BigDecimal cost;
    public StainType() {}

    public StainType(int stainTypeId, String name, String description, BigDecimal cost) {
        this.stainTypeId = stainTypeId;
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    public int getStainTypeId() {
        return stainTypeId;
    }

    public void setStainTypeId(int stainTypeId) {
        this.stainTypeId = stainTypeId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

}
