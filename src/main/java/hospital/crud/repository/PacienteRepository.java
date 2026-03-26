package sakurabudget.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sakurabudget.crud.model.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Integer> {
}