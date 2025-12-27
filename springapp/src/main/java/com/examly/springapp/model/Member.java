package com.examly.springapp.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;

@Entity
public class Member {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long memberId; 
  private String name;
  private String email;

  @OneToMany
  @JoinTable(name = "member_memberships",joinColumns = @JoinColumn(name = "member_id"),inverseJoinColumns = @JoinColumn(name = "membership_id"))
  private List<Membership> memberships;

  @OneToMany
  @JoinTable(name = "member_payments",joinColumns = @JoinColumn(name = "member_id"),inverseJoinColumns = @JoinColumn(name = "payment_id"))
  private List<Payment> payments;

  @OneToMany
  @JoinTable(name = "member_attendance",joinColumns = @JoinColumn(name = "member_id"),inverseJoinColumns = @JoinColumn(name = "attendance_id"))
  private List<Attendance> attendance;

  public Member() {
  }
  public Member(Long memberId, String name, String email,List<Membership> memberships,List<Payment> payments,List<Attendance> attendance) {
    this.memberId = memberId;
    this.name = name;
    this.email = email;
    this.memberships = memberships;
    this.payments = payments;
    this.attendance = attendance;
  }
  public Long getMemberId() {
    return memberId;
  }
  public void setMemberId(Long memberId) {
    this.memberId = memberId;
  }
  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }
  public String getEmail() {
    return email;
  }
  public void setEmail(String email) {
    this.email = email;
  }

  public List<Membership> getMemberships() {
    return memberships;
  }

  public void setMemberships(List<Membership> memberships) {
    this.memberships = memberships;
  }

  public List<Payment> getPayments() {
    return payments;
  }

  public void setPayments(List<Payment> payments) {
    this.payments = payments;
  }

  public List<Attendance> getAttendance() {
    return attendance;
  }

  public void setAttendance(List<Attendance> attendance) {
    this.attendance = attendance;
  }
}

