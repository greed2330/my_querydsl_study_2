package com.boot.springboot_mysql_querydsl.domain.member.service;

import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import com.boot.springboot_mysql_querydsl.domain.member.dto.MemberModifyFormDTO;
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

    public Member memberId(Long id) {
        return memberRepository.findById(id).get();
    }

    public Member memberModify(MemberModifyFormDTO dto) {
        Member member = memberRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("게시물이 존재하지 않습니다."));

        member.setName(dto.getName());
        member.setUsername(dto.getUsername());
        member.setPassword(dto.getPassword());
        member.setEmail(dto.getEmail());

        return member; // 저장 후 반환
    }
}
