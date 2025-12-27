package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;
import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberRepo memberRepo;
    
    @Override
    public Member addMember(Member member) {
        return memberRepo.save(member);
    }
    
    @Override
    public List<Member> getAllMembers() {
        return memberRepo.findAll();
    }
    
    @Override
    public Member getMemberById(Long id) {
        return memberRepo.findById(id).orElse(null);
    }
    
    @Override
    public Member updateMember(Long id, Member member) {
        if (memberRepo.existsById(id)) {
            member.setMemberId(id);
            return memberRepo.save(member);
        }
        return null;
    }
    
    @Override
    public List<Member> getMembersByPhone(String phone) {
        return memberRepo.findByPhone(phone);
    }
    
    @Override
    public List<Member> getMembersByEmail(String email) {
        return memberRepo.findByEmail(email);
    }
    @Override
    public void deleteMember(Long id) {
        memberRepo.deleteById(id);
    }
}
