package com.examly.springapp.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;

@Entity
public class Membership {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long membershipId;
  private LocalDate startDate;
  private LocalDate endDate;

  @OneToMany
  @JoinTable(
  name = "membership_payments",joinColumns = @JoinColumn(name = "membership_id"),inverseJoinColumns = @JoinColumn(name = "payment_id"))
  private List<Payment> payments;
  
  public Membership() {
  }
  public Membership(Long membershipId, LocalDate startDate, LocalDate endDate,List<Payment> payments) {
    this.membershipId = membershipId;
    this.startDate = startDate;
    this.endDate = endDate;
    this.payments = payments;
  }
  public Long getMembershipId() {
    return membershipId;
  }
  public void setMembershipId(Long membershipId) {
    this.membershipId = membershipId;
  }
  public LocalDate getStartDate() {
    return startDate;
  }
  public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
  }
  public LocalDate getEndDate() {
    return endDate;
  }
  public void setEndDate(LocalDate endDate) {
    this.endDate = endDate;
  }

  public List<Payment> getPayments() {
    return payments;
  }

  public void setPayments(List<Payment> payments) {
    this.payments = payments;
  }
}

