package com.techelevator.dao;

import com.techelevator.model.StainType;

import java.util.List;

public interface StainTypeDao {
    List<StainType> getAllStainTypes();
    StainType getStainTypeById(int stainTypeId);

}
