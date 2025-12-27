package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;

@Service
public interface MemberService {
    Member addMember(Member member);
    List<Member> getAllMember();
    Member getById(Long id);
    Member updateMember(Long id, Member member);
    List<Member> findByPhone(String phone);
    List<Member> findByEmail(String email);
    
} 
