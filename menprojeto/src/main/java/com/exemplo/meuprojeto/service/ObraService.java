package com.exemplo.meuprojeto.service;

import com.exemplo.meuprojeto.model.Aresta;
import com.exemplo.meuprojeto.repository.ArestaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ObraService {

    private final ArestaRepository arestaRepository;

    public ObraService(ArestaRepository arestaRepository) {
        this.arestaRepository = arestaRepository;
    }

    public Map<String, Object> calcularConcreto(ConcreteRequest request) {
        List<Aresta> arestas = arestaRepository.findAllById(request.arestaIds());
        List<Map<String, Object>> detalhes = new ArrayList<>();
        double totalM3 = 0.0;

        for (Aresta a : arestas) {
            double volume = a.getLargura() * request.alturaViga() * a.getComprimento();
            totalM3 += volume;

            Map<String, Object> item = new LinkedHashMap<>();
            item.put("aresta", a.getNome());
            item.put("largura_m", a.getLargura());
            item.put("alturaViga_m", request.alturaViga());
            item.put("comprimento_m", a.getComprimento());
            item.put("volume_m3", Math.round(volume * 1000.0) / 1000.0);
            detalhes.add(item);
        }

        Map<String, Object> resultado = new LinkedHashMap<>();
        resultado.put("vigas", detalhes);
        resultado.put("totalVolume_m3", Math.round(totalM3 * 1000.0) / 1000.0);
        return resultado;
    }

    public Map<String, Object> calcularTijolos(TijoloRequest request) {
        List<Aresta> arestas = arestaRepository.findAllById(request.arestaIds());
        double areaTijolo = request.comprimentoTijolo() * request.alturaTijolo();
        List<Map<String, Object>> detalhes = new ArrayList<>();
        long totalTijolos = 0;

        for (Aresta a : arestas) {
            double areaBruta = a.getComprimento() * a.getAltura();
            double areaJanela = a.isTemJanela() ? a.getComprimentoJanela() * a.getAlturaJanela() : 0.0;
            double areaPorta = a.isTemPorta() ? a.getComprimentoPorta() * a.getAlturaPorta() : 0.0;
            double areaUtil = areaBruta - areaJanela - areaPorta;
            long qtd = (long) Math.ceil((areaUtil / areaTijolo) * 1.10);
            totalTijolos += qtd;

            Map<String, Object> item = new LinkedHashMap<>();
            item.put("aresta", a.getNome());
            item.put("areaBruta_m2", Math.round(areaBruta * 100.0) / 100.0);
            item.put("areaJanela_m2", Math.round(areaJanela * 100.0) / 100.0);
            item.put("areaPorta_m2", Math.round(areaPorta * 100.0) / 100.0);
            item.put("areaUtil_m2", Math.round(areaUtil * 100.0) / 100.0);
            item.put("quantidadeTijolos", qtd);
            detalhes.add(item);
        }

        Map<String, Object> resultado = new LinkedHashMap<>();
        resultado.put("tijolo_cm", Map.of(
                "altura", request.alturaTijolo() * 100,
                "largura", request.larguraTijolo() * 100,
                "comprimento", request.comprimentoTijolo() * 100
        ));
        resultado.put("paredes", detalhes);
        resultado.put("totalTijolos", totalTijolos);
        return resultado;
    }
}