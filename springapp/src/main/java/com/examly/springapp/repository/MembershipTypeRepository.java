package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.MembershipType;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Long> {

    @Query("SELECT m FROM MembershipType m WHERE m.typeName = :name ORDER BY m.typeId ASC")
    public List<MembershipType> getMembershipTypesByName(@Param("name") String name);

    @Query("SELECT m FROM MembershipType m WHERE m.price BETWEEN :min AND :max ORDER BY m.typeId ASC")
    public List<MembershipType> getMembershipTypesByPriceRange(@Param("min") Float min,@Param("max") Float max);
    
    @Query("SELECT m FROM MembershipType m WHERE m.durationInMonths > :duration ORDER BY m.typeId ASC")
    public List<MembershipType> getMembershipTypesByDurationGreaterThan(@Param("duration") Integer duration);
    
    @Query("SELECT m FROM MembershipType m WHERE m.price < :value ORDER BY m.typeId ASC")
    public List<MembershipType> getMembershipTypesByPriceLessThan(@Param("value") Float value);
    
}
