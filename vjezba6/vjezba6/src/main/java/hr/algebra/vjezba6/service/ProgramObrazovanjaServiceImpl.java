package hr.algebra.vjezba6.service;

import hr.algebra.vjezba6.dto.ProgramObrazovanjaDTO;
import hr.algebra.vjezba6.repository.ProgramObrazovanjaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProgramObrazovanjaServiceImpl implements ProgramObrazovanjaService{

    private final ProgramObrazovanjaRepository programRepository;

    public ProgramObrazovanjaServiceImpl(ProgramObrazovanjaRepository programRepository){
        this.programRepository = programRepository;
    }

    @Override
    public List<ProgramObrazovanjaDTO> getAllProgrami(){
        return programRepository.findAll()
                .stream()
                .map(p -> new ProgramObrazovanjaDTO(
                        p.getProgramObrazovanjaId(),
                        p.getNazivPrograma(),
                        p.getCsvet()))
                .collect(Collectors.toList());
    }

    @Override
    public ProgramObrazovanjaDTO getProgramById(Long id){
        return programRepository.findById(id)
                .map(p-> new ProgramObrazovanjaDTO(
                        p.getProgramObrazovanjaId(),
                        p.getNazivPrograma(),
                        p.getCsvet()))
                .orElseThrow(() -> new RuntimeException("Program obrazovanja nije pronaden"));
    }
    @Override
    public ProgramObrazovanjaDTO save(ProgramObrazovanjaDTO dto){
        ProgramObrazovanjaDTO po = new ProgramObrazovanjaDTO();
        po.setNazivPrograma(dto.getNazivPrograma());
        po.setCsvet(dto.getCsvet());

        ProgramObrazovanjaDTO saved = programRepository.save(po);

        return new ProgramObrazovanjaDTO(saved.getProgramObrazovanjaId(),saved.getNazivPrograma(),saved.getCsvet());
    }

}
