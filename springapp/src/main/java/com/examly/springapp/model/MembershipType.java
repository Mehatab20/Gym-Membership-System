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
public class MembershipType {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long typeId;
  private String typeName;
  private float price;
  private int durationInMonths;
  
  @OneToMany
  @JoinTable(name = "membershiptype_memberships",joinColumns = @JoinColumn(name = "type_id"),inverseJoinColumns = @JoinColumn(name = "membership_id"))
  private List<Membership> memberships;


  public MembershipType() {
  }
  public MembershipType(Long typeId, String typeName, float price, int durationInMonths,List<Membership> memberships) {
    this.typeId = typeId;
    this.typeName = typeName;
    this.price = price;
    this.durationInMonths = durationInMonths;
    this.memberships = memberships;
  }
  public Long getTypeId() {
    return typeId;
  }
  public void setTypeId(Long typeId) {
    this.typeId = typeId;
  }
  public String getTypeName() {
    return typeName;
  }
  public void setTypeName(String typeName) {
    this.typeName = typeName;
  }
  public float getPrice() {
    return price;
  }
  public void setPrice(float price) {
    this.price = price;
  }
  public int getDurationInMonths() {
    return durationInMonths;
  }
  public void setDurationInMonths(int durationInMonths) {
    this.durationInMonths = durationInMonths;
  }

  public List<Membership> getMemberships() {
    return memberships;
  }

  public void setMemberships(List<Membership> memberships) {
    this.memberships = memberships;
  }
}

