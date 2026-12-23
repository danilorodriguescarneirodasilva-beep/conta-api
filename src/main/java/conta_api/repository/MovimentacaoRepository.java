package conta_api.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import conta_api.model.Movimentacao;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {
    List<Movimentacao> findByContaId(Long contaId);
}


