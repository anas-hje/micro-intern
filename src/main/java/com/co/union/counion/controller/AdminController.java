package com.co.union.counion.controller;

import com.co.union.gen.model.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.co.union.gen.api.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class  AdminController implements AdminApi {
    @Override
    public ResponseEntity<List<Building>> adminBuildingsGet() {
        return ResponseEntity.ok(new ArrayList<>());
    }

    @Override
    public ResponseEntity<Building> adminBuildingsPost(BuildingInput buildingInput) {
        return ResponseEntity.ok(new Building());
    }

    @Override
    public ResponseEntity<List<House>> adminHousesGet(String status, Integer userId) {
        return ResponseEntity.ok(new ArrayList<>());
    }

    @Override
    public ResponseEntity<Void> adminHousesNumberDelete(Integer number) {
        return new ResponseEntity<>( HttpStatus.OK );
    }

    @Override
    public ResponseEntity<House> adminHousesNumberGet(Integer number) {
        return ResponseEntity.ok(new House());
    }

    @Override
    public ResponseEntity<House> adminHousesNumberPut(Integer number, HouseInput houseInput) {
        return ResponseEntity.ok(new House());
    }

    @Override
    public ResponseEntity<House> adminHousesPost(HouseInput houseInput) {
        return ResponseEntity.ok(new House());
    }

    @Override
    public ResponseEntity<List<User>> adminUserQueryGet(byte[] query) {
        return ResponseEntity.ok(new ArrayList<>());
    }

    @Override
    public ResponseEntity<Void> adminUsersIdDelete(Integer id) {
        return new ResponseEntity<>( HttpStatus.OK );
    }

    @Override
    public ResponseEntity<User> adminUsersIdGet(Integer id) {
        return ResponseEntity.ok(new User());
    }

    @Override
    public ResponseEntity<User> adminUsersIdPut(Integer id, UserInput userInput) {
        return ResponseEntity.ok(new User());
    }

    @Override
    public ResponseEntity<User> adminUsersPost(UserInput userInput) {
        return ResponseEntity.ok(new User());
    }
}
