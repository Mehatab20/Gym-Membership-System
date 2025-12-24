package com.examly.springapp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Attendance;
import com.examly.springapp.repository.AttendanceRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository ar;

    public Attendance addAttendance(Attendance attendance){
        return ar.save(attendance);
    }

    public Optional<Attendance> getAttendance(Long id){
        return ar.findById(id);
    }
}
