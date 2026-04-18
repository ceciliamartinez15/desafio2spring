package sv.edu.udb.sistemaescolar2.controller;

import org.springframework.web.bind.annotation.*;
import sv.edu.udb.sistemaescolar2.model.Profesor;
import sv.edu.udb.sistemaescolar2.service.ProfesorService;

import java.util.List;

@RestController
@RequestMapping("/profesores")
public class ProfesorController {

    private final ProfesorService service;

    public ProfesorController(ProfesorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Profesor> listar() {
        return service.listar();
    }

    @PostMapping
    public Profesor guardar(@RequestBody Profesor profesor) {
        return service.guardar(profesor);
    }

    @PutMapping("/{id}")
    public Profesor actualizar(@PathVariable Long id, @RequestBody Profesor profesor) {
        return service.actualizar(id, profesor);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}