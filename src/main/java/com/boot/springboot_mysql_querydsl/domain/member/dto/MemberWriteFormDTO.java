package com.boot.springboot_mysql_querydsl.domain.member.dto;

import lombok.Data;

@Data
public class MemberWriteFormDTO {
    private String name;
    private String username;
    private String password;
    private String email;
}
