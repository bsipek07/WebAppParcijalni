package hr.algebra.vjezba6.controller;

import hr.algebra.vjezba6.dto.ProgramObrazovanjaDTO;
import hr.algebra.vjezba6.service.ProgramObrazovanjaService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/programi")
public class ProgramObrazovanjaController {

    private final ProgramObrazovanjaService programService;

    public ProgramObrazovanjaController (ProgramObrazovanjaService programService){
        this.programService=programService;
    }

    @GetMapping
    public List<ProgramObrazovanjaDTO> getAllProgrami(){
        return  programService.getAllProgrami();
    }

    @GetMapping("/{id}")
    public ProgramObrazovanjaDTO getProgramById(@PathVariable Long id){
        return programService.getProgramById(id);
    }

    @PostMapping
    public ProgramObrazovanjaDTO createProgram(@RequestBody @Valid ProgramObrazovanjaDTO programDTO){
        return programService.save(programDTO);
    }

    // dodaj save u program i upis servise i kreiranje programa i upisa

}