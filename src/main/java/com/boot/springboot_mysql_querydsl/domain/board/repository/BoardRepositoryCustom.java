package com.boot.springboot_mysql_querydsl.domain.board.repository;

import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BoardRepositoryCustom {

    Page<Board> boardList(String writer, Pageable pageable);
}
