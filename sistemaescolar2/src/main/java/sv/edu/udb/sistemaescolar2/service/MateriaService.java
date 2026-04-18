package sv.edu.udb.sistemaescolar2.service;

import org.springframework.stereotype.Service;
import sv.edu.udb.sistemaescolar2.model.Materia;
import sv.edu.udb.sistemaescolar2.repository.MateriaRepository;
import java.util.List;

@Service
public class MateriaService {

    private final MateriaRepository repo;

    public MateriaService(MateriaRepository repo) {
        this.repo = repo;
    }

    public List<Materia> listar() {
        return repo.findAll();
    }

    public Materia guardar(Materia materia) {
        return repo.save(materia);
    }

    public Materia actualizar(Long id, Materia materia) {
        materia.setId(id);
        return repo.save(materia);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}