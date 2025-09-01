package hr.algebra.vjezba6.service;

import hr.algebra.vjezba6.dto.ProgramObrazovanjaDTO;
import hr.algebra.vjezba6.dto.UpisDTO;

import java.util.List;

public interface UpisiService {

    List<UpisDTO> getAllUpisi();
    UpisDTO getUpisById(Long id);
    UpisDTO save(UpisDTO upisDTO);

    List<UpisDTO> getAllUpisiWithDetails();

}
