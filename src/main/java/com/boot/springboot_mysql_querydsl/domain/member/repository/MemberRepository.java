package com.boot.springboot_mysql_querydsl.domain.member.repository;

import com.boot.springboot_mysql_querydsl.domain.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Integer>, MemberRepositoryCustom {
}
