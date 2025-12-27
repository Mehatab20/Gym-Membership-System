package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Membership;
import com.examly.springapp.repository.MembershipRepository;

@Service
public class MembershipService {
   @Autowired
  private MembershipRepository mr;

  public Membership addMembership(Membership payment){
    return mr.save(payment);
  }

  public List<Membership> getAllMembership(){
    return mr.findAll();
  }

  public Membership getMembership(Long id){
    return mr.findById(id).orElseThrow(() -> new ResourceNotFoundException("No memeber found by id "+id));
  }
}

