package com.boot.springboot_mysql_querydsl.domain.board.controller;

import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardListDTO;
import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardModifyFormDTO;
import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardWriteFormDTO;
import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import com.boot.springboot_mysql_querydsl.domain.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public ResponseEntity<Board> boardModify(@RequestBody BoardModifyFormDTO dto) {

        Board board = boardService.boardModify(dto);

        return  ResponseEntity.ok().body(board);
    }

    @GetMapping("/board/list")
    public ResponseEntity<?> boardList(@RequestParam(value = "writer", required = false) String writer,
                                       @PageableDefault(page = 1, size = 10, sort = "id", direction = Sort.Direction.DESC)
                                       Pageable pageable,
                                       Model model) {

        PageRequest request = PageRequest.of(pageable.getPageNumber()-1, pageable.getPageSize(), Sort.by("id").descending());

        Page<BoardListDTO> boards = boardService.boardList(writer, request);

        return ResponseEntity.ok().body(boards);
    }

}
