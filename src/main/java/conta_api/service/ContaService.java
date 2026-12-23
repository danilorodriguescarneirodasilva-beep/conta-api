package conta_api.service;

import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.stereotype.Service;
import conta_api.model.Conta;
import conta_api.model.Movimentacao;
import conta_api.repository.ContaRepository;
import conta_api.repository.MovimentacaoRepository;
import conta_api.strategy.OperacaoStrategy;

@Service
public class ContaService {

    private final ContaRepository contaRepository;
    private final MovimentacaoRepository movimentacaoRepository;
    private final Map<String, OperacaoStrategy> estrategias;

    public ContaService(ContaRepository contaRepository,
                        MovimentacaoRepository movimentacaoRepository,
                        Map<String, OperacaoStrategy> estrategias) {
        this.contaRepository = contaRepository;
        this.movimentacaoRepository = movimentacaoRepository;
        this.estrategias = estrategias;
    }

    public Conta criarConta(String nomeTitular) {
        Conta conta = new Conta();
        conta.setNomeTitular(nomeTitular);
        conta.setSaldo(0.0);
        return contaRepository.save(conta);
    }

    public Conta consultar(Long id) {
        return contaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada"));
    }

    public Conta movimentar(Long id, String tipo, Double valor) {
        Conta conta = consultar(id);

        OperacaoStrategy estrategia = estrategias.get(tipo.toLowerCase() + "Strategy");
        if (estrategia == null) {
            throw new IllegalArgumentException("Tipo de movimentação inválido");
        }

        estrategia.aplicar(conta, valor);
        conta = contaRepository.save(conta);

        Movimentacao mov = new Movimentacao();
        mov.setTipo(tipo);
        mov.setValor(valor);
        mov.setData(LocalDateTime.now());
        mov.setConta(conta);
        movimentacaoRepository.save(mov);

        return conta;
    }

    public java.util.List<Movimentacao> listarMovimentacoes(Long id) {
    consultar(id); // garante que a conta existe
    return movimentacaoRepository.findByContaId(id);
}
public Map<String, Double> resumo(Long id) {
    Conta conta = consultar(id);
    double recebido = 0.0;
    double sacado = 0.0;

    for (Movimentacao mov : listarMovimentacoes(id)) {
        if ("deposito".equalsIgnoreCase(mov.getTipo())) {
            recebido += mov.getValor();
        } else if ("saque".equalsIgnoreCase(mov.getTipo())) {
            sacado += mov.getValor();
        }
    }

    return Map.of(
            "saldo", conta.getSaldo(),
            "totalRecebido", recebido,
            "totalSacado", sacado
    );
}
}
