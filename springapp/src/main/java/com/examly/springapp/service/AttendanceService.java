package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Attendance;
import com.examly.springapp.repository.AttendanceRepository;

@Service
public class AttendanceService {

  @Autowired
  private AttendanceRepository ar;

  public Attendance addAttendance(Attendance attendance){
    return ar.save(attendance);
  }

  public List<Attendance> getAllAttendance(){
    return ar.findAll();
  }

  public Attendance getAttendance(Long id){
    return ar.findById(id).orElseThrow(() -> new ResourceNotFoundException("No memeber found by id "+id));
  }
}

