package com.boot.springboot_mysql_querydsl.domain.board.service;

import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardListDTO;
import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardModifyFormDTO;
import com.boot.springboot_mysql_querydsl.domain.board.dto.BoardWriteFormDTO;
import com.boot.springboot_mysql_querydsl.domain.board.entity.Board;
import com.boot.springboot_mysql_querydsl.domain.board.repository.BoardRepository;
import com.boot.springboot_mysql_querydsl.domain.member.entity.Member;
import com.boot.springboot_mysql_querydsl.domain.member.repository.MemberRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class BoardService {

    private final BoardRepository boardRepository;
    private final MemberRepository memberRepository;

    public Board boardWrite(BoardWriteFormDTO dto) {
        Board board = new Board();
        board.setWriter(dto.getWriter());
        board.setTitle(dto.getTitle());
        board.setContent(dto.getContent());

        return boardRepository.save(board);
    }


    public Page<BoardListDTO> boardList(String writer, Pageable pageable) {
        return boardRepository.boardList(writer, pageable);
    }

    public Board boardId(Long id) {
        return boardRepository.findById(id).get();
    }


    public Board boardModify(BoardModifyFormDTO dto) {
        Member member = memberRepository.findById(2L).get();

        Board board = boardRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("게시물이 존재하지 않습니다."));

        board.setId(dto.getId());
        board.setMember(member);
        board.setWriter(dto.getWriter());
        board.setTitle(dto.getTitle());
        board.setContent(dto.getContent());

        return board; // 저장 후 반환
    }
}
