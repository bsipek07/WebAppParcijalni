package hr.algebra.vjezba6.service;

import hr.algebra.vjezba6.controller.UpisController;
import hr.algebra.vjezba6.dto.PolaznikDTO;
import hr.algebra.vjezba6.dto.ProgramObrazovanjaDTO;
import hr.algebra.vjezba6.dto.UpisDTO;
import hr.algebra.vjezba6.repository.UpisRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UpisiServiceImpl implements UpisiService {

    private final UpisRepository upisRepository;

    public UpisiServiceImpl(UpisRepository upisRepository){
        this.upisRepository=upisRepository;
    }

    @Override
    public List<UpisDTO> getAllUpisi() {
        return upisRepository.findAll()
                .stream()
                .map(u -> new UpisDTO(
                        u.getUpisId(),
                        null,
                        null
                ))
                .collect(Collectors.toList());
    }
    @Override
    public UpisDTO getUpisById(Long id) {
        return upisRepository.findById(id)
                .map(u -> new UpisDTO(
                        u.getUpisId(),
                        null,
                        null
                ))
                .orElseThrow(() -> new RuntimeException("Upis nije pronađen"));
    }

    @Override
    public List<UpisDTO> getAllUpisiWithDetails() {
        return upisRepository.findAll()
                .stream()
                .map(u -> new UpisDTO(
                        u.getUpisId(),
                        new PolaznikDTO(
                                u.getPolaznik().getPolaznikId(),
                                u.getPolaznik().getIme(),
                                u.getPolaznik().getPrezime()
                        ),
                        new ProgramObrazovanjaDTO(
                                u.getProgramObrazovanja().getProgramObrazovanjaId(),
                                u.getProgramObrazovanja().getNazivPrograma(),
                                u.getProgramObrazovanja().getCsvet()
                        )
                ))
                .collect(Collectors.toList());
    }
    @Override
    public  UpisDTO save(UpisDTO dto){
        UpisDTO entity = new UpisDTO();
        entity.setPolaznik(dto.getPolaznik());
        entity.setProgramObrazovanja(dto.getProgramObrazovanja());

        UpisDTO saved = upisRepository.save(entity);

        return new UpisDTO(saved.getUpisId(),saved.getPolaznik(),saved.getProgramObrazovanja());

    }
}
