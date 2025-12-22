package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

    @GetMapping("/{id}")
    public String getMembershipType(@PathVariable Long id){
        return "ok";
    }
}
