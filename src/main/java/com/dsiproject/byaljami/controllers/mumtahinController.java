package com.dsiproject.byaljami.controllers;

import com.dsiproject.byaljami.dtos.mumtahinDTO;
import com.dsiproject.byaljami.services.mumtahinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mumtahin")
public class mumtahinController {
    @Autowired
    private mumtahinService mumtainService;

    @PostMapping
    public mumtahinDTO createMumtahin(@RequestBody mumtahinDTO mumtahinDTO) {
        return mumtainService.createMumtahin(mumtahinDTO);
    }

    @GetMapping
    public java.util.List<mumtahinDTO> getAllMumtahin() {
        return mumtainService.getAllMumtahins();
    }

    @GetMapping("/{id}")
    public mumtahinDTO getMumtahinById(@PathVariable Long id) {
        return mumtainService.getMumtahinById(id);
    }

    @PutMapping("/{id}")
    public mumtahinDTO updateMumtahin(@PathVariable Long id, @RequestBody mumtahinDTO mumtahinDTO) {
        return mumtainService.updateMumtahin(id, mumtahinDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteMumtahin(@PathVariable Long id) {
        mumtainService.deleteMumtahin(id);
    }
}
