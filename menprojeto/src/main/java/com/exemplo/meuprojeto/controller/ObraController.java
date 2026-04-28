package com.exemplo.meuprojeto.controller;

import com.exemplo.meuprojeto.model.Aresta;
import com.exemplo.meuprojeto.model.Comodo;
import com.exemplo.meuprojeto.model.Vertice;
import com.exemplo.meuprojeto.repository.ArestaRepository;
import com.exemplo.meuprojeto.repository.ComodoRepository;
import com.exemplo.meuprojeto.repository.VerticeRepository;
import com.exemplo.meuprojeto.service.ConcreteRequest;
import com.exemplo.meuprojeto.service.ObraService;
import com.exemplo.meuprojeto.service.TijoloRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/obra")
public class ObraController {

    private final ObraService obraService;
    private final ArestaRepository arestaRepository;
    private final VerticeRepository verticeRepository;
    private final ComodoRepository comodoRepository;

    public ObraController(ObraService obraService,
                          ArestaRepository arestaRepository,
                          VerticeRepository verticeRepository,
                          ComodoRepository comodoRepository) {
        this.obraService = obraService;
        this.arestaRepository = arestaRepository;
        this.verticeRepository = verticeRepository;
        this.comodoRepository = comodoRepository;
    }

    @PostMapping("/vertices")
    public ResponseEntity<Vertice> salvarVertice(@RequestBody Vertice vertice) {
        return ResponseEntity.ok(verticeRepository.save(vertice));
    }

    @GetMapping("/vertices")
    public ResponseEntity<List<Vertice>> listarVertices() {
        return ResponseEntity.ok(verticeRepository.findAll());
    }

    @PostMapping("/arestas")
    public ResponseEntity<Aresta> salvarAresta(@RequestBody Aresta aresta) {
        return ResponseEntity.ok(arestaRepository.save(aresta));
    }

    @GetMapping("/arestas")
    public ResponseEntity<List<Aresta>> listarArestas() {
        return ResponseEntity.ok(arestaRepository.findAll());
    }

    @PostMapping("/comodos")
    public ResponseEntity<Comodo> salvarComodo(@RequestBody Comodo comodo) {
        return ResponseEntity.ok(comodoRepository.save(comodo));
    }

    @GetMapping("/comodos")
    public ResponseEntity<List<Comodo>> listarComodos() {
        return ResponseEntity.ok(comodoRepository.findAll());
    }

    @PostMapping("/calcular/concreto")
    public ResponseEntity<Map<String, Object>> calcularConcreto(@RequestBody ConcreteRequest request) {
        return ResponseEntity.ok(obraService.calcularConcreto(request));
    }

    @PostMapping("/calcular/tijolos")
    public ResponseEntity<Map<String, Object>> calcularTijolos(@RequestBody TijoloRequest request) {
        return ResponseEntity.ok(obraService.calcularTijolos(request));
    }
}