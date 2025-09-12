package com.boot.springboot_mysql_querydsl.domain.board.repository;

import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<Board,Long>, BoardRepositoryCustom {
}
