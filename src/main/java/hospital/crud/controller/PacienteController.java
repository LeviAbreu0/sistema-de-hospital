package sakurabudget.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sakurabudget.crud.model.Paciente;
import sakurabudget.crud.repository.PacienteRepository;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteRepository repository;

    @GetMapping
    public List<Paciente> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Paciente salvar(@RequestBody Paciente p) {
        return repository.save(p);
    }
}