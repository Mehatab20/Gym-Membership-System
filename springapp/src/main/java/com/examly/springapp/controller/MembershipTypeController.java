package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.exception.ResourceNotFoundException;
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
    MembershipType mt = mts.getMembershipTypesById(id);
    return new ResponseEntity<>(mt, HttpStatus.OK);
  }

  @GetMapping("/name/{name}")
public ResponseEntity<?> getMembershipTypesByName(@PathVariable String name) {
    List<MembershipType> list = mts.getMembershipTypesByName(name);

    if (list.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No membership types found");
    }

    return ResponseEntity.ok(list);
}


  @GetMapping("/price")
  public ResponseEntity<?> getMembershipTypesByPriceRange(
      @RequestParam Float min,
      @RequestParam Float max) {

    List<MembershipType> list = mts.getMembershipTypesByPriceRange(min, max);

    if (list.isEmpty()) {
       throw new ResourceNotFoundException("No range found");
    }
    return new ResponseEntity<>(list, HttpStatus.OK);
  }
  
 @GetMapping("/duration-greater/{duration}")
public ResponseEntity<?> getByDurationGreater(@PathVariable Integer duration) {
    List<MembershipType> list = mts.getMembershipTypesByDurationGreaterThan(duration);

    if (list.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No membership types found with duration greater than " + duration);
    }

    return ResponseEntity.ok(list);
}



  @GetMapping("/price-less/{value}")
public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Float value) {
    List<MembershipType> list = mts.getMembershipTypesByPriceLessThan(value);

    if (list.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No membership types found");
    }

    return ResponseEntity.ok(list);
}


}
