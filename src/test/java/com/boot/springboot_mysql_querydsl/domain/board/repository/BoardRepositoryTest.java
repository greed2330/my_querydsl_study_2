package com.boot.springboot_mysql_querydsl.domain.board.repository;

import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BoardRepositoryTest {
    @Autowired
    private BoardRepository boardRepository;

    @Test
    void saveBoardsTest() {
        for (int i = 1; i <= 1000; i++) {
            Board board = new Board(
                    null,
                    "제목 " + i,
                    "내용 " + i,
                    "작성자" + i
            );
            boardRepository.save(board);
        }
    }
}