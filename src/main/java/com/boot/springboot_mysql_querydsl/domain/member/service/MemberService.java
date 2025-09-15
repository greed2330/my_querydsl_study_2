package com.boot.springboot_mysql_querydsl.domain.member.service;

import com.boot.springboot_mysql_querydsl.domain.member.dto.MemberWriteFormDTO;
import com.boot.springboot_mysql_querydsl.domain.member.entity.Member;
import com.boot.springboot_mysql_querydsl.domain.member.repository.MemberRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService {

    private final MemberRepository memberRepository;


    public Member memberWrite(MemberWriteFormDTO dto) {

        Member member  = new Member();
        member.setName(dto.getName());
        member.setUsername(dto.getUsername());
        member.setPassword(dto.getPassword());
        member.setEmail(dto.getEmail());

        return memberRepository.save(member);
    }

    public Page<Member> memberList(String username, Pageable pageable) {
        return memberRepository.memberList(username, pageable);
    }
}
