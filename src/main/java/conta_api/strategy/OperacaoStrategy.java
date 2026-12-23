package conta_api.strategy;

import conta_api.model.Conta;

public interface OperacaoStrategy {
    void aplicar(Conta conta, Double valor);
}

