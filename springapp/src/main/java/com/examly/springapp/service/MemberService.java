package com.examly.springapp.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;

@Service
public class MemberService {

  @Autowired
  private MemberRepository mr;

  public Member addMember(Member member){
    return mr.save(member);
  }

  public List<Member> getMembers(){
    return mr.findAll();
  }


  public Member getMember(Long id){
    return mr.findById(id).orElseThrow(() -> new ResourceNotFoundException("No member found by the id "+id));
  }

  public Member updateMember(Long id,Member member){
    Member updatedMember = mr.findById(id).orElseThrow(() -> new ResourceNotFoundException("No member found by the id "+id));
    updatedMember.setMemberId(id);
    updatedMember.setName(member.getName());
    updatedMember.setEmail(member.getEmail());
    return mr.save(updatedMember);
  }

  public void deleteMemberById(Long id){
    mr.deleteById(id);
  }

  public List<Member> getPaginatedMembers(int page,int size){
    Page<Member> pageResult = mr.findAll(PageRequest.of(page, size));
    return pageResult.getContent();
  }
  
}

