package com.examly.springapp.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;

@Service
public class MemberService {

    @Autowired
    private MemberRepository mr;

    public Member addMember(Member member){
        return mr.save(member);
    }

    public Optional<Member> getMember(Long id){
        return mr.findById(id);
    }

    public Member updateMember(Long id,Member member){
        Member updatedMember = mr.findById(id).orElseThrow();
        updatedMember.setMemberId(id);
        updatedMember.setName(member.getName());
        updatedMember.setEmail(member.getEmail());
        return mr.save(updatedMember);
    }

    public List<Member> getPaginatedMembers(int page,int size){
        Page<Member> pageResult = mr.findAll(PageRequest.of(page, size));
        return pageResult.getContent();
    }
    
}
