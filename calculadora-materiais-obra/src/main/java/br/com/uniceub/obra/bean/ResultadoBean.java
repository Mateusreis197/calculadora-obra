package br.com.uniceub.obra.bean;

import br.com.uniceub.obra.model.Orcamento;
import br.com.uniceub.obra.repository.OrcamentoRepository;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;

/**
 * Backing bean da tela resultado.xhtml. Recebe o número do orçamento via
 * parâmetro de URL (f:viewParam) e carrega o registro persistido no banco,
 * comprovando que o dado sobreviveu à gravação via JPA.
 */
@Named
@ViewScoped
public class ResultadoBean implements Serializable {

    private String numero;
    private Orcamento orcamento;

    private final OrcamentoRepository orcamentoRepository = new OrcamentoRepository();

    public void carregar() {
        if (numero != null && !numero.isBlank()) {
            orcamento = orcamentoRepository.buscarPorNumero(numero);
        }
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Orcamento getOrcamento() {
        return orcamento;
    }
}
