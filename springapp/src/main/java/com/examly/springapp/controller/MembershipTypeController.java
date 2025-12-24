package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

    @Autowired
    private MembershipTypeService mts;

    @PostMapping
    public ResponseEntity<MembershipType> addMembershipType(
            @RequestBody MembershipType membershipType) {
        return new ResponseEntity<>(mts.addMembershipType(membershipType), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> updateMembershipType(
            @PathVariable Long id,
            @RequestBody MembershipType membershipType) {
        return new ResponseEntity<>(mts.updateMembershipType(id, membershipType), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<MembershipType>> getMembershipTypes() {
        return new ResponseEntity<>(mts.getMembershipTypes(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getMembershipTypesById(@PathVariable Long id) {
        MembershipType mt = mts.getMembershipTypesById(id).orElse(null);
        return new ResponseEntity<>(mt, HttpStatus.OK);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String name) {
        List<MembershipType> list = mts.getMembershipTypesByName(name);

        if (list.isEmpty()) {
            return new ResponseEntity<>("No membership types found", HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/price")
    public ResponseEntity<?> getMembershipTypesByPriceRange(
            @RequestParam Float min,
            @RequestParam Float max) {

        List<MembershipType> list = mts.getMembershipTypesByPriceRange(min, max);

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/duration-greater/{value}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable Integer value) {

        List<MembershipType> list = mts.getMembershipTypesByDurationGreaterThan(value);

        if (list.isEmpty()) {
            return new ResponseEntity<>(
                "No membership types found with duration greater than " + value,
                HttpStatus.NO_CONTENT
            );
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/price-less/{value}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Float value) {

        List<MembershipType> list = mts.getMembershipTypesByPriceLessThan(value);

        if (list.isEmpty()) {
            return new ResponseEntity<>("No membership types found", HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}