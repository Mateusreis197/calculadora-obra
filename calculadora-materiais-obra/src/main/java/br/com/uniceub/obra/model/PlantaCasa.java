package br.com.uniceub.obra.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.io.Serializable;

/**
 * Representa a "planta" da casa do ponto de vista do usuário final.
 *
 * Decisão de UX: em vez de pedir upload de um arquivo de planta (DWG/PDF),
 * o que exigiria um interpretador de desenho de engenharia, o usuário informa
 * as medidas essenciais da obra através de um formulário simples e guiado
 * (área construída, perímetro das paredes, altura do pé-direito, número de
 * pavimentos, número de cômodos e tipo de fundação). Isso é rápido de
 * preencher, não exige nenhum software externo, e é o suficiente para
 * alimentar as fórmulas de consumo de materiais.
 */
@Embeddable
public class PlantaCasa implements Serializable {

    @Column(name = "area_construida_m2", nullable = false)
    private double areaConstruidaM2;

    @Column(name = "perimetro_m", nullable = false)
    private double perimetroM;

    @Column(name = "altura_parede_m", nullable = false)
    private double alturaParedeM;

    @Column(name = "numero_pavimentos", nullable = false)
    private int numeroPavimentos;

    @Column(name = "numero_comodos", nullable = false)
    private int numeroComodos;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_fundacao", nullable = false)
    private TipoFundacao tipoFundacao;

    public PlantaCasa() {
    }

    public PlantaCasa(double areaConstruidaM2, double perimetroM, double alturaParedeM,
                       int numeroPavimentos, int numeroComodos, TipoFundacao tipoFundacao) {
        this.areaConstruidaM2 = areaConstruidaM2;
        this.perimetroM = perimetroM;
        this.alturaParedeM = alturaParedeM;
        this.numeroPavimentos = numeroPavimentos;
        this.numeroComodos = numeroComodos;
        this.tipoFundacao = tipoFundacao;
    }

    /** Área total de parede a ser erguida (perímetro x altura x pavimentos). */
    public double calcularAreaParedeM2() {
        return perimetroM * alturaParedeM * numeroPavimentos;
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
}
