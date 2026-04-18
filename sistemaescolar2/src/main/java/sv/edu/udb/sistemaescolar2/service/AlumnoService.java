package sv.edu.udb.sistemaescolar2.service;

import org.springframework.stereotype.Service;
import sv.edu.udb.sistemaescolar2.model.Alumno;
import sv.edu.udb.sistemaescolar2.model.Materia;
import sv.edu.udb.sistemaescolar2.repository.AlumnoRepository;
import sv.edu.udb.sistemaescolar2.repository.MateriaRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class AlumnoService {

    private final AlumnoRepository repo;
    private final MateriaRepository materiaRepo;

    public AlumnoService(AlumnoRepository repo, MateriaRepository materiaRepo) {
        this.repo = repo;
        this.materiaRepo = materiaRepo;
    }

    public List<Alumno> listar() {
        return repo.findAll();
    }

    public Alumno guardar(Alumno alumno) {
        Set<Materia> materiasReales = new HashSet<>();
        if (alumno.getMaterias() != null) {
            for (Materia m : alumno.getMaterias()) {
                // Buscamos la materia por ID para que Hibernate sepa que ya existe
                materiaRepo.findById(m.getId()).ifPresent(materiasReales::add);
            }
        }
        alumno.setMaterias(materiasReales);
        return repo.save(alumno);
    }

    public Alumno actualizar(Long id, Alumno alumno) {
        alumno.setId(id);
        return repo.save(alumno);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}