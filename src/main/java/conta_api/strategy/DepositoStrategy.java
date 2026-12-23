package conta_api.strategy;

import org.springframework.stereotype.Component;
import conta_api.model.Conta;

@Component
public class DepositoStrategy implements OperacaoStrategy {

    @Override
    public void aplicar(Conta conta, Double valor) {
        conta.setSaldo(conta.getSaldo() + valor);
    }
}
