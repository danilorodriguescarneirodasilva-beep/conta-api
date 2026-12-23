package conta_api.controller;

import java.util.Map;
import org.springframework.http.HttpStatus;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import conta_api.model.Conta;
import conta_api.model.Movimentacao;
import conta_api.service.ContaService;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final ContaService contaService;

    public ContaController(ContaService contaService) {
        this.contaService = contaService;
    }

    @PostMapping
    public Conta criar(@RequestParam String nomeTitular) {
        return contaService.criarConta(nomeTitular);
    }

    @GetMapping("/{id}")
    public Conta consultar(@PathVariable Long id) {
        return contaService.consultar(id);
    }

    @PostMapping("/{id}/movimentar")
    public Conta movimentar(@PathVariable Long id,
                            @RequestParam String tipo,
                            @RequestParam Double valor) {
        return contaService.movimentar(id, tipo, valor);
    }

    @GetMapping("/{id}/movimentacoes")
    public List<Movimentacao> movimentacoes(@PathVariable Long id) {
        return contaService.listarMovimentacoes(id);
    }

    @GetMapping("/{id}/resumo")
    public Map<String, Double> resumo(@PathVariable Long id) {
        return contaService.resumo(id);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
@ExceptionHandler(IllegalArgumentException.class)
public Map<String, String> tratarErro(IllegalArgumentException e) {
    return Map.of("erro", e.getMessage());
}
}

