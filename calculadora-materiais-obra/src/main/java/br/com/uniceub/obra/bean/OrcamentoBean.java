package br.com.uniceub.obra.bean;

import br.com.uniceub.obra.model.Orcamento;
import br.com.uniceub.obra.model.PlantaCasa;
import br.com.uniceub.obra.model.TipoFundacao;
import br.com.uniceub.obra.repository.OrcamentoRepository;
import br.com.uniceub.obra.service.CalculadoraMateriaisService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Backing bean da tela index.xhtml (Etapa 1: submissão da solicitação de orçamento).
 * Fica na sessão de visualização (ViewScoped) enquanto o usuário preenche o formulário.
 */
@Named
@ViewScoped
public class OrcamentoBean implements Serializable {

    private String nomeUsuario;
    private double areaConstruidaM2;
    private double perimetroM;
    private double alturaParedeM;
    private int numeroPavimentos = 1;
    private int numeroComodos;
    private TipoFundacao tipoFundacao = TipoFundacao.RADIER;
    private BigDecimal margemLucroPercentual = new BigDecimal("20");

    private Orcamento orcamentoCalculado;

    private final CalculadoraMateriaisService calculadoraService = new CalculadoraMateriaisService();
    private final OrcamentoRepository orcamentoRepository = new OrcamentoRepository();

    public String calcular() {
        try {
            PlantaCasa planta = new PlantaCasa(
                    areaConstruidaM2, perimetroM, alturaParedeM,
                    numeroPavimentos, numeroComodos, tipoFundacao);

            Orcamento orcamento = calculadoraService.calcular(planta, nomeUsuario, margemLucroPercentual);
            orcamentoCalculado = orcamentoRepository.salvar(orcamento);

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Orçamento gerado com sucesso!", "Número: " + orcamentoCalculado.getNumeroOrcamento()));

            return "resultado?faces-redirect=true&numero=" + orcamentoCalculado.getNumeroOrcamento();
        } catch (IllegalArgumentException e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao calcular orçamento", e.getMessage()));
            return null;
        }
    }

    public TipoFundacao[] getTiposFundacaoDisponiveis() {
        return TipoFundacao.values();
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public double getAreaConstruidaM2() {
        return areaConstruidaM2;
    }

    public void setAreaConstruidaM2(double areaConstruidaM2) {
        this.areaConstruidaM2 = areaConstruidaM2;
    }

    public double getPerimetroM() {
        return perimetroM;
    }

    public void setPerimetroM(double perimetroM) {
        this.perimetroM = perimetroM;
    }

    public double getAlturaParedeM() {
        return alturaParedeM;
    }

    public void setAlturaParedeM(double alturaParedeM) {
        this.alturaParedeM = alturaParedeM;
    }

    public int getNumeroPavimentos() {
        return numeroPavimentos;
    }

    public void setNumeroPavimentos(int numeroPavimentos) {
        this.numeroPavimentos = numeroPavimentos;
    }

    public int getNumeroComodos() {
        return numeroComodos;
    }

    public void setNumeroComodos(int numeroComodos) {
        this.numeroComodos = numeroComodos;
    }

    public TipoFundacao getTipoFundacao() {
        return tipoFundacao;
    }

    public void setTipoFundacao(TipoFundacao tipoFundacao) {
        this.tipoFundacao = tipoFundacao;
    }

    public BigDecimal getMargemLucroPercentual() {
        return margemLucroPercentual;
    }

    public void setMargemLucroPercentual(BigDecimal margemLucroPercentual) {
        this.margemLucroPercentual = margemLucroPercentual;
    }

    public Orcamento getOrcamentoCalculado() {
        return orcamentoCalculado;
    }
}
