package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Payment;
import com.examly.springapp.repository.PaymentRepository;


@Service
public class PaymentService {
  @Autowired
  private PaymentRepository pr;

  public Payment addPayment(Payment payment){
    return pr.save(payment);
  }

  public List<Payment> getAllPayment(){
    return pr.findAll();
  }

  public Payment getPayment(Long id){
    return pr.findById(id).orElseThrow(() -> new ResourceNotFoundException("No memeber found by id "+id));
  }
}

