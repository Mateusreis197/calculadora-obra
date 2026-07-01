package br.com.uniceub.obra.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Um item de material calculado dentro de um orçamento (ex: "Cimento", 120, "saco").
 * Demonstra o relacionamento ORM muitos-para-um com {@link Orcamento} e o
 * encapsulamento dos dados (todos os atributos são privados, acessados via getters/setters).
 */
@Entity
@Table(name = "item_material")
public class ItemMaterial implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nome_material", nullable = false, length = 60)
    private String nomeMaterial;

    @Column(name = "unidade_medida", nullable = false, length = 15)
    private String unidadeMedida;

    @Column(name = "quantidade", nullable = false)
    private BigDecimal quantidade;

    @Column(name = "valor_unitario", nullable = false)
    private BigDecimal valorUnitario;

    @Column(name = "valor_total", nullable = false)
    private BigDecimal valorTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orcamento_id", nullable = false)
    private Orcamento orcamento;

    public ItemMaterial() {
    }

    public ItemMaterial(String nomeMaterial, String unidadeMedida, BigDecimal quantidade, BigDecimal valorUnitario) {
        this.nomeMaterial = nomeMaterial;
        this.unidadeMedida = unidadeMedida;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.valorTotal = quantidade.multiply(valorUnitario);
    }

    public Long getId() {
        return id;
    }

    public String getNomeMaterial() {
        return nomeMaterial;
    }

    public void setNomeMaterial(String nomeMaterial) {
        this.nomeMaterial = nomeMaterial;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public BigDecimal getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(BigDecimal quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Orcamento getOrcamento() {
        return orcamento;
    }

    public void setOrcamento(Orcamento orcamento) {
        this.orcamento = orcamento;
    }
}
