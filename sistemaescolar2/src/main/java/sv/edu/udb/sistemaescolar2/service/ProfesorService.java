package sv.edu.udb.sistemaescolar2.service;

import org.springframework.stereotype.Service;
import sv.edu.udb.sistemaescolar2.model.Profesor;
import sv.edu.udb.sistemaescolar2.repository.ProfesorRepository;

import java.util.List;

@Service
public class ProfesorService {

    private final ProfesorRepository repo;

    public ProfesorService(ProfesorRepository repo) {
        this.repo = repo;
    }

    public List<Profesor> listar() {
        return repo.findAll();
    }

    public Profesor guardar(Profesor profesor) {
        return repo.save(profesor);
    }

    public Profesor actualizar(Long id, Profesor profesor) {
        profesor.setId(id);
        return repo.save(profesor);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}