package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Membership;
import com.examly.springapp.service.MembershipService;

@RestController
@RequestMapping("/api/memberships")
public class MembershipController {

  @Autowired
  private MembershipService ms;

  @PostMapping
  public ResponseEntity<Membership> addMembership(@RequestBody Membership member){
    return new ResponseEntity<>(ms.addMembership(member),HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Membership>> getAllMembership(){
    return new ResponseEntity<>(ms.getAllMembership(),HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Membership> getMembership(@PathVariable Long id){
    return new ResponseEntity<>(ms.getMembership(id),HttpStatus.OK);
  }
}

