package com.boot.springboot_mysql_querydsl.domain.member.controller;

import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardModifyFormDTO;
import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import com.boot.springboot_mysql_querydsl.domain.member.dto.MemberModifyFormDTO;
import com.boot.springboot_mysql_querydsl.domain.member.dto.MemberWriteFormDTO;
import com.boot.springboot_mysql_querydsl.domain.member.entity.Member;
import com.boot.springboot_mysql_querydsl.domain.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/API")
public class MemberRestController {

    private final MemberService memberService;

    @PostMapping("/member/write")
    public ResponseEntity<Member> memberWrite(@RequestBody MemberWriteFormDTO dto) {
        Member member  = memberService.memberWrite(dto);
        return ResponseEntity.ok().body(member);
    }


    @PostMapping("/member/modify")
    public ResponseEntity<Member> memberModify(@RequestBody MemberModifyFormDTO dto) {

        Member member = memberService.memberModify(dto);

        return  ResponseEntity.ok().body(member);
    }


}
