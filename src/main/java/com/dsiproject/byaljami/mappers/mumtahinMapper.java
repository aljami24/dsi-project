package com.dsiproject.byaljami.mappers;

import com.dsiproject.byaljami.dtos.mumtahinDTO;
import com.dsiproject.byaljami.entities.Board;
import com.dsiproject.byaljami.entities.Mumtahin;
import com.dsiproject.byaljami.repository.boardRepo;
import org.springframework.beans.factory.annotation.Autowired;


public class mumtahinMapper {

    @Autowired
    private static boardRepo boardRepo;

    public static Mumtahin mapToMumtahin(mumtahinDTO mumtahinDTO) {
        Mumtahin mumtahin = new Mumtahin();
        mumtahin.setId(mumtahinDTO.getId());
        mumtahin.setMName(mumtahinDTO.getMName());
        mumtahin.setFatherName(mumtahinDTO.getFatherName());
        mumtahin.setMotherName(mumtahinDTO.getMotherName());
        mumtahin.setEmail(mumtahinDTO.getEmail());
        mumtahin.setAddress(mumtahinDTO.getAddress());
        mumtahin.setPhone(mumtahinDTO.getPhone());
        mumtahin.setGender(mumtahinDTO.getGender());
        if (mumtahinDTO.getBoardId() != null) {
            Board board = boardRepo.findById(mumtahinDTO.getBoardId())
                    .orElseThrow(() -> new RuntimeException("Board not found with id " + mumtahinDTO.getBoardId()));
            mumtahin.setBoard(board);
        }
        return mumtahin;
    }

    public static mumtahinDTO mapToMumtahinDTO(Mumtahin mumtahin) {
        mumtahinDTO mumtahinDTO = new mumtahinDTO();
        mumtahinDTO.setId(mumtahin.getId());
        mumtahinDTO.setMName(mumtahin.getMName());
        mumtahinDTO.setFatherName(mumtahin.getFatherName());
        mumtahinDTO.setMotherName(mumtahin.getMotherName());
        mumtahinDTO.setEmail(mumtahin.getEmail());
        mumtahinDTO.setAddress(mumtahin.getAddress());
        mumtahinDTO.setPhone(mumtahin.getPhone());
        mumtahinDTO.setGender(mumtahin.getGender());
        if (mumtahin.getBoard() != null) {
            mumtahinDTO.setBoardId(mumtahin.getBoard().getId());
        }
        return mumtahinDTO;
    }
}
