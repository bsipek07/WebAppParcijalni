package hr.algebra.vjezba6.service;

import hr.algebra.vjezba6.dto.ProgramObrazovanjaDTO;

import java.util.List;

public interface ProgramObrazovanjaService {

    List<ProgramObrazovanjaDTO> getAllProgrami();
    ProgramObrazovanjaDTO getProgramById(Long id);
    ProgramObrazovanjaDTO save(ProgramObrazovanjaDTO programObrazovanjaDTO);
}
