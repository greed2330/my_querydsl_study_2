package com.boot.springboot_mysql_querydsl.domain.board.repository;

import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import com.boot.springboot_mysql_querydsl.domain.board.entity.QBoard;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class BoardRepositoryImpl implements BoardRepositoryCustom {

    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public Page<Board> boardList(String writer, Pageable pageable) {
        QBoard board = QBoard.board;

        // 조건절 (작성자 검색)
        BooleanBuilder builder = new BooleanBuilder();
        if (writer != null && !writer.isEmpty()) {
            builder.and(board.writer.contains(writer));
        }

        // 데이터 목록 조회
        List<Board> content = jpaQueryFactory
                .selectFrom(board)
                .where(builder)
                .orderBy(board.id.desc())  // 최신순 정렬
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        // 전체 카운트 조회
        long total = jpaQueryFactory
                .select(board.count())
                .from(board)
                .where(builder)
                .fetchOne();

        return new PageImpl<>(content, pageable, total);
    }

}
