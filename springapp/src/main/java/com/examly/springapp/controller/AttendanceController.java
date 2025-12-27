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

import com.examly.springapp.model.Attendance;
import com.examly.springapp.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

  @Autowired
  private AttendanceService as;

  @PostMapping
  public ResponseEntity<Attendance> addAttendance(@RequestBody Attendance attendance){
    return new ResponseEntity<>(as.addAttendance(attendance),HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Attendance>> getAllAttendance(){
    return new ResponseEntity<>(as.getAllAttendance(),HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Attendance> getAttendance(@PathVariable Long id){
    return new ResponseEntity<>(as.getAttendance(id),HttpStatus.OK);
  }
}

