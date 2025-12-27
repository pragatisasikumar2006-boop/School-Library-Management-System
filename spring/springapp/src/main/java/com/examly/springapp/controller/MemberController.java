package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    MemberService memberService;
    @PostMapping
    public ResponseEntity<Member> addMember(@RequestBody Member member){
        return new ResponseEntity<> (memberService.addMember(member),HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Member>> getAllMembers(){
        return ResponseEntity.ok(memberService.getAllMember());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Member> getById(@PathVariable Long id){
        return ResponseEntity.ok(memberService.getById(id));
    }
    @PutMapping("{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id,@RequestBody Member member){
        return ResponseEntity.ok(memberService.updateMember(id, member));
    }
    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> findByPhone(@PathVariable String phone){
        List<Member> members=memberService.findByPhone(phone);
        if(members.isEmpty()){
            return new ResponseEntity<>("No member found with phone: 9999999999",HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(members,HttpStatus.OK);
    }
    @GetMapping("email/{email}")
    public ResponseEntity<?> findByEmail(@PathVariable String email){
        List<Member> members=memberService.findByEmail(email);
        return ResponseEntity.ok(members);
    }
}
