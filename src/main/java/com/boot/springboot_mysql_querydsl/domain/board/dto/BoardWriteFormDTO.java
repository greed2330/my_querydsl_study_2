package com.boot.springboot_mysql_querydsl.domain.board.dto;

import lombok.Data;

@Data
public class BoardWriteFormDTO {

    private String title;
    private String content;
    private String writer;
}
