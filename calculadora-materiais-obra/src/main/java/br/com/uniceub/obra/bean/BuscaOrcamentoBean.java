package br.com.uniceub.obra.bean;

import br.com.uniceub.obra.model.Orcamento;
import br.com.uniceub.obra.repository.OrcamentoRepository;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Backing bean da tela busca.xhtml - permite localizar orçamentos já
 * calculados por número de orçamento ou por nome do usuário.
 */
@Named
@ViewScoped
public class BuscaOrcamentoBean implements Serializable {

    private String numeroOrcamento;
    private String nomeUsuario;
    private List<Orcamento> resultados = new ArrayList<>();
    private boolean pesquisado;

    private final OrcamentoRepository orcamentoRepository = new OrcamentoRepository();

    public void buscarPorNumero() {
        resultados = new ArrayList<>();
        Orcamento encontrado = orcamentoRepository.buscarPorNumero(numeroOrcamento);
        if (encontrado != null) {
            resultados.add(encontrado);
        }
        pesquisado = true;
    }

    public void buscarPorNome() {
        resultados = orcamentoRepository.buscarPorNomeUsuario(nomeUsuario);
        pesquisado = true;
    }

    public String getNumeroOrcamento() {
        return numeroOrcamento;
    }

    public void setNumeroOrcamento(String numeroOrcamento) {
        this.numeroOrcamento = numeroOrcamento;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public List<Orcamento> getResultados() {
        return resultados;
    }

    public boolean isPesquisado() {
        return pesquisado;
    }
}
