package br.com.uniceub.obra.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Orçamento calculado a partir de uma {@link PlantaCasa}.
 *
 * numeroOrcamento e nomeUsuario são indexados para permitir a busca exigida
 * no enunciado ("buscar orçamentos por meio do número de orçamento ou nome do usuário").
 */
@Entity
@Table(name = "orcamento",
        indexes = {
                @Index(name = "idx_numero_orcamento", columnList = "numero_orcamento", unique = true),
                @Index(name = "idx_nome_usuario", columnList = "nome_usuario")
        })
public class Orcamento implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "numero_orcamento", nullable = false, unique = true, length = 20)
    private String numeroOrcamento;

    @Column(name = "nome_usuario", nullable = false, length = 120)
    private String nomeUsuario;

    @Column(name = "data_criacao", nullable = false)
    private LocalDateTime dataCriacao;

    @Embedded
    private PlantaCasa planta;

    @Column(name = "margem_lucro_percentual", nullable = false)
    private BigDecimal margemLucroPercentual;

    @Column(name = "custo_materiais", nullable = false)
    private BigDecimal custoMateriais;

    @Column(name = "valor_final", nullable = false)
    private BigDecimal valorFinal;

    @OneToMany(mappedBy = "orcamento", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<ItemMaterial> itens = new ArrayList<>();

    public Orcamento() {
    }

    public void adicionarItem(ItemMaterial item) {
        item.setOrcamento(this);
        this.itens.add(item);
    }

    public Long getId() {
        return id;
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

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public PlantaCasa getPlanta() {
        return planta;
    }

    public void setPlanta(PlantaCasa planta) {
        this.planta = planta;
    }

    public BigDecimal getMargemLucroPercentual() {
        return margemLucroPercentual;
    }

    public void setMargemLucroPercentual(BigDecimal margemLucroPercentual) {
        this.margemLucroPercentual = margemLucroPercentual;
    }

    public BigDecimal getCustoMateriais() {
        return custoMateriais;
    }

    public void setCustoMateriais(BigDecimal custoMateriais) {
        this.custoMateriais = custoMateriais;
    }

    public BigDecimal getValorFinal() {
        return valorFinal;
    }

    public void setValorFinal(BigDecimal valorFinal) {
        this.valorFinal = valorFinal;
    }

    public List<ItemMaterial> getItens() {
        return itens;
    }

    public void setItens(List<ItemMaterial> itens) {
        this.itens = itens;
    }
}
