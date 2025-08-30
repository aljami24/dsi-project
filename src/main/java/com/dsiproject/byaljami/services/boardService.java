package com.dsiproject.byaljami.services;

import com.dsiproject.byaljami.dtos.boardDTO;

import java.util.List;

public interface boardService {
    boardDTO createBoard(boardDTO boardDTO);

    List<boardDTO> gellAllBoards();

    boardDTO getBoardById(Long id);

    boardDTO updateBoard(Long id, boardDTO boardDTO);

    void deleteBoard(Long id);
}
