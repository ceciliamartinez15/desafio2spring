package sv.edu.udb.sistemaescolar2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sv.edu.udb.sistemaescolar2.model.Materia;

public interface MateriaRepository extends JpaRepository<Materia, Long> {
}