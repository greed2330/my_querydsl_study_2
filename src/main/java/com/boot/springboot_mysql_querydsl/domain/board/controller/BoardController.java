package com.boot.springboot_mysql_querydsl.domain.board.controller;

import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardListDTO;
import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import com.boot.springboot_mysql_querydsl.domain.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @GetMapping("/board/write")
    public String boardWrite() {
        return "board/write";
    }


    @GetMapping("/board/list")
    public String boardList(@RequestParam(value = "writer", required = false) String writer,
                        @PageableDefault(page = 1, size = 10, sort = "id", direction = Sort.Direction.DESC)
                        Pageable pageable,
                        Model model) {

        PageRequest request = PageRequest.of(pageable.getPageNumber()-1, pageable.getPageSize(), Sort.by("id").descending());

        Page<BoardListDTO> boards = boardService.boardList(writer, request);
        model.addAttribute("boards", boards);
        return "board/list";
    }

    @GetMapping("/board/detail/{id}")
    public String boardDetail(@PathVariable Long id, Model model) {
        Board board = boardService.boardId(id);
        model.addAttribute("board", board);
        return "board/detail";
    }

    @GetMapping("/board/modify/{id}")
    public String boardModify(@PathVariable Long id, Model model) {
        Board board = boardService.boardId(id);
        model.addAttribute("board", board);
        return "board/modify";
    }
}
