package com.boot.springboot_mysql_querydsl.domain.member.controller;

import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import com.boot.springboot_mysql_querydsl.domain.member.entity.Member;
import com.boot.springboot_mysql_querydsl.domain.member.repository.MemberRepository;
import com.boot.springboot_mysql_querydsl.domain.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;


    @GetMapping("/member/write")
    public String memberWrite() {
        return "member/write";
    }


    @GetMapping("/member/list")
    public String boardList(@RequestParam(value = "username", required = false) String username,
                            @PageableDefault(page = 1, size = 10, sort = "id", direction = Sort.Direction.DESC)
                            Pageable pageable,
                            Model model) {

        PageRequest request = PageRequest.of(pageable.getPageNumber()-1, pageable.getPageSize(), Sort.by("id").descending());

        Page<Member> members = memberService.memberList(username, request);
        model.addAttribute("members", members);
        return "member/list";
    }


}
