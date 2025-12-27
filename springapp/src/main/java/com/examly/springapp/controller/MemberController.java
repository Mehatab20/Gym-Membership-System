package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController {

  @Autowired
  private MemberService ms;

  @GetMapping("/page/{page}/{size}")
  public ResponseEntity<List<Member>> getPaginatedMembers(@PathVariable int page,@PathVariable int size){
    return new ResponseEntity<>(ms.getPaginatedMembers(page, size),HttpStatus.OK);
  }

  @PostMapping
  public ResponseEntity<Member> addMember(@RequestBody Member member){
    return new ResponseEntity<>(ms.addMember(member), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Member>> getMembers(){
    return new ResponseEntity<>(ms.getMembers(),HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Member> getMemberById(@PathVariable Long id){
    return new ResponseEntity<>(ms.getMember(id),HttpStatus.OK);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Member> updateMember(@PathVariable Long id,@RequestBody Member member){
    return new ResponseEntity<>(ms.updateMember(id,member),HttpStatus.OK);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteMamberById(@PathVariable Long id){
    ms.deleteMemberById(id);
    return new ResponseEntity<>(null,HttpStatus.OK);
  }
}

