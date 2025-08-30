package com.dsiproject.byaljami.services;

import com.dsiproject.byaljami.dtos.mumtahinDTO;

import java.util.List;

public interface mumtahinService {
    mumtahinDTO createMumtahin(mumtahinDTO mumtahinDTO);

    List<mumtahinDTO> getAllMumtahins();

    mumtahinDTO getMumtahinById(Long id);

    mumtahinDTO updateMumtahin(Long id, mumtahinDTO mumtahinDTO);

    void deleteMumtahin(Long id);
}
