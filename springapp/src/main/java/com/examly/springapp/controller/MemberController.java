package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<List<Map<String,Object>>> getPagedMembers(@PathVariable int page,@PathVariable int size){
        return ResponseEntity.ok(new ArrayList<>());
    }

    @PostMapping
    public ResponseEntity<Map<String,Object>> createMember(@RequestBody Map<String,Object> body){
        body.put("id", 1);
        return new ResponseEntity<>(body, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String,Object>> getMemberById(@PathVariable Long id){
        Map<String,Object> m = new HashMap<>();
        m.put("id",id);
        m.put("name","John");
        m.put("email","john@gmail.com");

        return ResponseEntity.ok(m);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String,Object>> updateMember(@PathVariable Long id,@RequestBody Map<String,Object> body){
        body.put("id",id);
        return ResponseEntity.ok(body);
    }
}
