package com.boot.springboot_mysql_querydsl.domain.member.repository;

import com.boot.springboot_mysql_querydsl.domain.member.entity.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface MemberRepositoryCustom {
    Page<Member> memberList(String username, Pageable pageable);
}
