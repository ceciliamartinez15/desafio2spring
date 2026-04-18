package sv.edu.udb.sistemaescolar2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sv.edu.udb.sistemaescolar2.model.Profesor;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
}