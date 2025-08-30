package com.dsiproject.byaljami.mappers;

import com.dsiproject.byaljami.dtos.boardDTO;
import com.dsiproject.byaljami.entities.Board;

public class boardMapper {
    // DTO → Entity
    public static Board mapToBoard(boardDTO boardDTO) {
        Board board = new Board();
        board.setId(boardDTO.getId());
        board.setBordName(boardDTO.getBordName());
        board.setAddress(boardDTO.getAddress());
        board.setContact(boardDTO.getContact());
        if (boardDTO.getMumtahinList() != null) {
            board.setMumtahinList(
                    boardDTO.getMumtahinList().stream()
                            .map(mumtahinMapper::mapToMumtahin)
                            .peek(m -> m.setBoard(board)) // relation maintain
                            .toList()
            );
        }
        return board;
    }

    // Entity → DTO
    public static boardDTO mapToBoardDTO(Board board) {
        boardDTO boardDTO = new boardDTO();
        boardDTO.setId(board.getId());
        boardDTO.setBordName(board.getBordName());
        boardDTO.setAddress(board.getAddress());
        boardDTO.setContact(board.getContact());
        if (board.getMumtahinList() != null) {
            boardDTO.setMumtahinList(board.getMumtahinList().stream()
                    .map(mumtahinMapper::mapToMumtahinDTO)
                    .toList());
        }
        return boardDTO;
    }
}
