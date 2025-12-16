package com.examly.springapp.model;

import java.sql.Date;
import java.sql.Time;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long attendanceId;
    public Attendance() {
    }
    private long memberId;
    private Date date;
    private Time checkInTime;
    private Time checkOutTime;
    public Attendance(long attendanceId, int memberId, Date date, Time checkInTime, Time checkOutTime) {
        this.attendanceId = attendanceId;
        this.memberId = memberId;
        this.date = date;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
    }
    public long getAttendanceId() {
        return attendanceId;
    }
    public void setAttendanceId(long attendanceId) {
        this.attendanceId = attendanceId;
    }
    public long getMemberId() {
        return memberId;
    }
    public void setMemberId(long memberId) {
        this.memberId = memberId;
    }
    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }
    public Time getCheckInTime() {
        return checkInTime;
    }
    public void setCheckInTime(Time checkInTime) {
        this.checkInTime = checkInTime;
    }
    public Time getCheckOutTime() {
        return checkOutTime;
    }
    public void setCheckOutTime(Time checkOutTime) {
        this.checkOutTime = checkOutTime;
    }
}
