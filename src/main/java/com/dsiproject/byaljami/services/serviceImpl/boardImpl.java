package com.dsiproject.byaljami.services.serviceImpl;

import com.dsiproject.byaljami.dtos.boardDTO;
import com.dsiproject.byaljami.entities.Board;
import com.dsiproject.byaljami.mappers.boardMapper;
import com.dsiproject.byaljami.repository.boardRepo;
import com.dsiproject.byaljami.services.boardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class boardImpl implements boardService {

    @Autowired
    private boardRepo boardRepo;

    @Override
    public boardDTO createBoard(boardDTO boardDTO) {
        Board board = boardMapper.mapToBoard(boardDTO);
        Board savedBoard = boardRepo.save(board);
        return boardMapper.mapToBoardDTO(savedBoard);
    }

    @Override
    public List<boardDTO> gellAllBoards() {
        return boardRepo.findAll().stream().map(boardMapper::mapToBoardDTO).toList();
    }

    @Override
    public boardDTO getBoardById(Long id) {
        Board byId = boardRepo.findById(id).orElseThrow();
        return boardMapper.mapToBoardDTO(byId);
    }

    @Override
    public boardDTO updateBoard(Long id, boardDTO boardDTO) {
        Board board = boardRepo.findById(id).orElseThrow();
        board.setBordName(boardDTO.getBordName());
        board.setAddress(boardDTO.getAddress());
        board.setContact(boardDTO.getContact());
        Board updatedBoard = boardRepo.save(board);
        return boardMapper.mapToBoardDTO(updatedBoard);
    }

    @Override
    public void deleteBoard(Long id) {
        boardRepo.deleteById(id);
    }
}
