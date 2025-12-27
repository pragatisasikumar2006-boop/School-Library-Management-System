package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

@Service
public class MemberServiceImpl implements MemberService{
    @Autowired
    private MemberRepo memberRepo;

    @Override
    public Member addMember(Member member) {
        return memberRepo.save(member);
        
    }

    @Override
    public List<Member> getAllMember() {
        return memberRepo.findAll();
    }

    @Override
    public Member getById(Long id) {
        return memberRepo.findById(id).orElse(null);
    }

    @Override
    public Member updateMember(Long id, Member member) {
        Member existing=memberRepo.findById(id).orElse(null);
        if(existing!=null){
            existing.setName(member.getName());
            existing.setEmail(member.getEmail());
            existing.setPhone(member.getPhone());
            return memberRepo.save(existing);
        }
        return null;
    }

    @Override
    public List<Member> findByPhone(String phone) {
        return memberRepo.findByPhone(phone);
    }

    @Override
    public List<Member> findByEmail(String email) {
        return memberRepo.findByEmail(email);
    }
    
}
