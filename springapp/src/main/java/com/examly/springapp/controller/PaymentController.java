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

import com.examly.springapp.model.Payment;
import com.examly.springapp.service.PaymentService;

@RestController
@RequestMapping
public class PaymentController {
  @Autowired
  private PaymentService ps;

  @PostMapping
  public ResponseEntity<Payment> addMembership(@RequestBody Payment member){
    return new ResponseEntity<>(ps.addPayment(member),HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Payment>> getAllMembership(){
    return new ResponseEntity<>(ps.getAllPayment(),HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Payment> getMembership(@PathVariable Long id){
    return new ResponseEntity<>(ps.getPayment(id),HttpStatus.OK);
  }
}

