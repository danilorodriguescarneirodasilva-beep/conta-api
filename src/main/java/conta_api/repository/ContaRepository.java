package conta_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import conta_api.model.Conta;

public interface ContaRepository extends JpaRepository<Conta, Long> {
}
