package br.com.uniceub.obra.service;

import br.com.uniceub.obra.model.ItemMaterial;
import br.com.uniceub.obra.model.Orcamento;
import br.com.uniceub.obra.model.PlantaCasa;
import br.com.uniceub.obra.model.TipoFundacao;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Regras de cálculo de consumo de materiais, baseadas em índices de consumo
 * consagrados e simplificados da construção civil (traços/consumos médios
 * de referência). Os valores de índice e preço unitário podem ser ajustados
 * conforme a região/fornecedor sem alterar a estrutura do serviço.
 *
 * Esta classe é pura (sem dependência de JPA/JSF), o que permite testá-la
 * isoladamente - ver teste_standalone/CalculoStandaloneTest.java.
 */
public class CalculadoraMateriaisService {

    // Índices médios de consumo (valores de referência didáticos)
    private static final double TIJOLOS_POR_M2_PAREDE = 25.0;      // unidades/m²
    private static final double CIMENTO_SACOS_POR_M2_PAREDE = 0.30; // sacos de 50kg / m²
    private static final double AREIA_M3_POR_M2_PAREDE = 0.03;      // m³ / m²
    private static final double FERRO_KG_POR_M2_CONSTRUIDO = 8.0;   // kg / m²

    // Fatores de fundação (variam o volume de concreto conforme o tipo)
    private static final double CONCRETO_M3_POR_M2_RADIER = 0.10;
    private static final double CONCRETO_M3_POR_M2_SAPATA = 0.06;
    private static final double CONCRETO_M3_POR_M2_VIGA_BALDRAME = 0.08;

    // Preços unitários de referência (R$)
    private static final BigDecimal PRECO_TIJOLO = new BigDecimal("0.85");
    private static final BigDecimal PRECO_SACO_CIMENTO = new BigDecimal("32.00");
    private static final BigDecimal PRECO_M3_AREIA = new BigDecimal("120.00");
    private static final BigDecimal PRECO_KG_FERRO = new BigDecimal("7.50");
    private static final BigDecimal PRECO_M3_CONCRETO = new BigDecimal("450.00");

    public Orcamento calcular(PlantaCasa planta, String nomeUsuario, BigDecimal margemLucroPercentual) {
        if (planta == null) {
            throw new IllegalArgumentException("A planta da casa é obrigatória.");
        }
        if (nomeUsuario == null || nomeUsuario.isBlank()) {
            throw new IllegalArgumentException("O nome do usuário é obrigatório.");
        }
        if (planta.getAreaConstruidaM2() <= 0 || planta.getPerimetroM() <= 0 || planta.getAlturaParedeM() <= 0) {
            throw new IllegalArgumentException("As medidas da planta devem ser maiores que zero.");
        }

        double areaParede = planta.calcularAreaParedeM2();

        BigDecimal qtdTijolos = arredondar(areaParede * TIJOLOS_POR_M2_PAREDE);
        BigDecimal qtdCimento = arredondar(areaParede * CIMENTO_SACOS_POR_M2_PAREDE);
        BigDecimal qtdAreia = arredondar(areaParede * AREIA_M3_POR_M2_PAREDE);
        BigDecimal qtdFerro = arredondar(planta.getAreaConstruidaM2() * FERRO_KG_POR_M2_CONSTRUIDO);
        BigDecimal qtdConcreto = arredondar(planta.getAreaConstruidaM2() * fatorConcreto(planta.getTipoFundacao()));

        Orcamento orcamento = new Orcamento();
        orcamento.setNumeroOrcamento(gerarNumeroOrcamento());
        orcamento.setNomeUsuario(nomeUsuario);
        orcamento.setDataCriacao(LocalDateTime.now());
        orcamento.setPlanta(planta);
        orcamento.setMargemLucroPercentual(margemLucroPercentual);

        orcamento.adicionarItem(new ItemMaterial("Tijolo (6 furos)", "un", qtdTijolos, PRECO_TIJOLO));
        orcamento.adicionarItem(new ItemMaterial("Cimento", "saco 50kg", qtdCimento, PRECO_SACO_CIMENTO));
        orcamento.adicionarItem(new ItemMaterial("Areia média", "m³", qtdAreia, PRECO_M3_AREIA));
        orcamento.adicionarItem(new ItemMaterial("Ferro/Aço CA-50", "kg", qtdFerro, PRECO_KG_FERRO));
        orcamento.adicionarItem(new ItemMaterial("Concreto (fundação)", "m³", qtdConcreto, PRECO_M3_CONCRETO));

        BigDecimal custoMateriais = orcamento.getItens().stream()
                .map(ItemMaterial::getValorTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal fatorMargem = BigDecimal.ONE.add(
                margemLucroPercentual.divide(new BigDecimal("100"), 6, RoundingMode.HALF_UP));

        orcamento.setCustoMateriais(custoMateriais.setScale(2, RoundingMode.HALF_UP));
        orcamento.setValorFinal(custoMateriais.multiply(fatorMargem).setScale(2, RoundingMode.HALF_UP));

        return orcamento;
    }

    private double fatorConcreto(TipoFundacao tipo) {
        if (tipo == null) {
            return CONCRETO_M3_POR_M2_RADIER;
        }
        return switch (tipo) {
            case RADIER -> CONCRETO_M3_POR_M2_RADIER;
            case SAPATA -> CONCRETO_M3_POR_M2_SAPATA;
            case VIGA_BALDRAME -> CONCRETO_M3_POR_M2_VIGA_BALDRAME;
        };
    }

    private BigDecimal arredondar(double valor) {
        return BigDecimal.valueOf(valor).setScale(2, RoundingMode.HALF_UP);
    }

    private String gerarNumeroOrcamento() {
        // Ex: ORC-2026-A1B2C3D4
        String sufixo = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "ORC-" + LocalDateTime.now().getYear() + "-" + sufixo;
    }
}
