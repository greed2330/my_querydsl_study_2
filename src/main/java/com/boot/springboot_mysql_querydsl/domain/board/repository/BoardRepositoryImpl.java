package com.boot.springboot_mysql_querydsl.domain.board.repository;

import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardListDTO;
import com.boot.springboot_mysql_querydsl.domain.board.entity.QBoard;
import com.boot.springboot_mysql_querydsl.domain.member.entity.QMember;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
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
    public Page<BoardListDTO> boardList(String writer, Pageable pageable) {
        QBoard board = QBoard.board;
        QMember member = QMember.member;

        // 데이터 목록 조회
        List<BoardListDTO> content = jpaQueryFactory
                .select(Projections.constructor(BoardListDTO.class,
                        board.id,
                        board.title,
                        board.content,
                        board.writer,
                        board.member.name)) // member.name 매핑
                .from(board)
                .join(board.member, member)
                .where(
                        eqWriter(writer, board),   // 👈 별도 메서드로 분리된 조건
                        board.member.id.eq(member.id)
                )
                .orderBy(board.id.desc())     // 최신순 정렬
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        // 전체 카운트 조회
        long total = jpaQueryFactory
                .select(board.count())
                .from(board)
                .where(eqWriter(writer, board))  // 👈 재사용 가능
                .fetchOne();

        return new PageImpl<>(content, pageable, total);
    }


    /**
     * 작성자 검색 조건 (writer 파라미터 분리)
     */
    private BooleanExpression eqWriter(String writer, QBoard board) {
        if (writer == null || writer.isEmpty()) {
            return null; // where 절에서 무시됨
        }
        return board.writer.contains(writer);
    }

}
