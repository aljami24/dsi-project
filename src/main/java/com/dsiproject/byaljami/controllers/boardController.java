package com.dsiproject.byaljami.controllers;

import com.dsiproject.byaljami.dtos.boardDTO;
import com.dsiproject.byaljami.services.boardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequestMapping("/board")
public class boardController {
    @Autowired
    private boardService boardService;

//    @GetMapping("/api")
//    public String index(Model model) {
//        model.addAttribute("title", "Board API");
//        return "index";
//    }

    @PostMapping
    public boardDTO createBoard(@RequestBody boardDTO boardDTO) {
        return boardService.createBoard(boardDTO);
    }

    //
    @GetMapping
    public List<boardDTO> getBoard() {
        return boardService.gellAllBoards();
    }

    @GetMapping("/{id}")
    public boardDTO getBoardById(@PathVariable Long id) {
        return boardService.getBoardById(id);
    }

    //
    @PutMapping("/{id}")
    public boardDTO updateBoard(@PathVariable Long id, @RequestBody boardDTO boardDTO) {
        return boardService.updateBoard(id, boardDTO);
    }

    //
    @DeleteMapping("/{id}")
    public void deleteBoard(@PathVariable Long id) {
        boardService.deleteBoard(id);
    }
}
