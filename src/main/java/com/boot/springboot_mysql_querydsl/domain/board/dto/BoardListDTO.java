package com.boot.springboot_mysql_querydsl.domain.board.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BoardListDTO {
    private Long id;
    private String title;
    private String content;
    private String writer;
    private String name;
}
