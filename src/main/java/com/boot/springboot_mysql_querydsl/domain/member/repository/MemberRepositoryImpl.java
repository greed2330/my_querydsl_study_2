package com.boot.springboot_mysql_querydsl.domain.member.repository;

import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import com.boot.springboot_mysql_querydsl.domain.board.entity.QBoard;
import com.boot.springboot_mysql_querydsl.domain.member.entity.Member;
import com.boot.springboot_mysql_querydsl.domain.member.entity.QMember;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MemberRepositoryImpl implements MemberRepositoryCustom {

    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public Page<Member> memberList(String username, Pageable pageable) {
        QMember member = QMember.member;

        // 조건절 (작성자 검색)
        BooleanBuilder builder = new BooleanBuilder();
        if (username != null && !username.isEmpty()) {
            builder.and(member.username.contains(username));
        }

        // 데이터 목록 조회
        List<Member> content = jpaQueryFactory
                .selectFrom(member)
                .where(builder)
                .orderBy(member.id.desc())  // 최신순 정렬
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        // 전체 카운트 조회
        long total = jpaQueryFactory
                .select(member.count())
                .from(member)
                .where(builder)
                .fetchOne();

        return new PageImpl<>(content, pageable, total);
    }
}
