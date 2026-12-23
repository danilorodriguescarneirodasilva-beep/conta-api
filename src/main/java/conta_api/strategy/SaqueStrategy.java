package conta_api.strategy;

import org.springframework.stereotype.Component;

import conta_api.model.Conta;

@Component

public class SaqueStrategy implements OperacaoStrategy {

    @Override
    public void aplicar(Conta conta, Double valor) {
        if (valor > conta.getSaldo()) {
            throw new IllegalArgumentException("Valor maior que o saldo disponível");
        }
        conta.setSaldo(conta.getSaldo() - valor);
    }
}

