package com.boot.springboot_mysql_querydsl.domain.board.controller;

import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardModifyFormDTO;
import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardWriteFormDTO;
import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import com.boot.springboot_mysql_querydsl.domain.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/API")
public class BoardRestController {

    private final BoardService boardService;

    @PostMapping("/board/write")
    public ResponseEntity<Board> boardWrite(@RequestBody BoardWriteFormDTO dto) {

        Board board = boardService.boardWrite(dto);

        return  ResponseEntity.ok().body(board);
    }

    @PostMapping("/board/modify")
    public ResponseEntity<Board> memberModify(@RequestBody BoardModifyFormDTO dto) {

        Board board = boardService.boardModify(dto);

        return  ResponseEntity.ok().body(board);
    }

}
