package sv.edu.udb.sistemaescolar2.controller;

import org.springframework.web.bind.annotation.*;
import sv.edu.udb.sistemaescolar2.model.Materia;
import sv.edu.udb.sistemaescolar2.service.MateriaService;
import java.util.List;

@RestController
@RequestMapping("/materias")
public class MateriaController {

    private final MateriaService service;

    public MateriaController(MateriaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Materia> listar() {
        return service.listar();
    }

    @PostMapping
    public Materia guardar(@RequestBody Materia materia) {
        return service.guardar(materia);
    }

    @PutMapping("/{id}")
    public Materia actualizar(@PathVariable Long id, @RequestBody Materia materia) {
        return service.actualizar(id, materia);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}