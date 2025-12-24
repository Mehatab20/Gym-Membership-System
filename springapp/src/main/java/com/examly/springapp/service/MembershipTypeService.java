package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;

@Service
public class MembershipTypeService {

    @Autowired
    private MembershipTypeRepository mtr;

    public MembershipType addMembershipType(MembershipType membershipType) {
        return mtr.save(membershipType);
    }

    public MembershipType updateMembershipType(Long id, MembershipType membershipType) {
        MembershipType existing = mtr.findById(id).orElseThrow();

        existing.setTypeName(membershipType.getTypeName());
        existing.setPrice(membershipType.getPrice());
        existing.setDurationInMonths(membershipType.getDurationInMonths());

        return mtr.save(existing);
    }

    public List<MembershipType> getMembershipTypes() {
        return mtr.findAll();
    }

    public Optional<MembershipType> getMembershipTypesById(Long id) {
        return mtr.findById(id);
    }

    public List<MembershipType> getMembershipTypesByName(String name){
        return mtr.getMembershipTypesByName(name);
    }
    
    public List<MembershipType> getMembershipTypesByPriceRange(Float min,Float max){
        return mtr.getMembershipTypesByPriceRange(min,max);
    }

    public List<MembershipType> getMembershipTypesByDurationGreaterThan(Integer value){
        return mtr.getMembershipTypesByDurationGreaterThan(value);
    }

    public List<MembershipType> getMembershipTypesByPriceLessThan(Float value){
        return mtr.getMembershipTypesByPriceLessThan(value);
    }
    
}
