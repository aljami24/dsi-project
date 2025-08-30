package com.dsiproject.byaljami.services.serviceImpl;

import com.dsiproject.byaljami.dtos.mumtahinDTO;
import com.dsiproject.byaljami.entities.Mumtahin;
import com.dsiproject.byaljami.mappers.mumtahinMapper;
import com.dsiproject.byaljami.repository.mumtahinRepo;
import com.dsiproject.byaljami.services.mumtahinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class mumtahinImpl implements mumtahinService {

    @Autowired
    private mumtahinRepo mumtahinRepo;

    @Override
    public mumtahinDTO createMumtahin(mumtahinDTO mumtahinDTO) {
        Mumtahin mumtahin = mumtahinMapper.mapToMumtahin(mumtahinDTO);
        Mumtahin savedMumtahin = mumtahinRepo.save(mumtahin);
        return mumtahinMapper.mapToMumtahinDTO(savedMumtahin);
    }

    @Override
    public List<mumtahinDTO> getAllMumtahins() {
        return mumtahinRepo.findAll().stream().map(mumtahinMapper::mapToMumtahinDTO).toList();
    }

    @Override
    public mumtahinDTO getMumtahinById(Long id) {
        Mumtahin m = mumtahinRepo.findById(id).orElseThrow();
        return mumtahinMapper.mapToMumtahinDTO(m);
    }

    @Override
    public mumtahinDTO updateMumtahin(Long id, mumtahinDTO mumtahinDTO) {
        Mumtahin existingMumtahin = mumtahinRepo.findById(id).orElseThrow();
        existingMumtahin.setMName(mumtahinDTO.getMName());
        existingMumtahin.setFatherName(mumtahinDTO.getFatherName());
        existingMumtahin.setMotherName(mumtahinDTO.getMotherName());
        existingMumtahin.setEmail(mumtahinDTO.getEmail());
        existingMumtahin.setPhone(mumtahinDTO.getPhone());
        existingMumtahin.setAddress(mumtahinDTO.getAddress());
        existingMumtahin.setGender(mumtahinDTO.getGender());
        Mumtahin updatedMumtahin = mumtahinRepo.save(existingMumtahin);
        return mumtahinMapper.mapToMumtahinDTO(updatedMumtahin);
    }

    @Override
    public void deleteMumtahin(Long id) {
        mumtahinRepo.deleteById(id);
    }
}
