package com.treinoapi.controller;

import com.treinoapi.model.Treino;
import com.treinoapi.service.TreinoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/treinos")
public class TreinoController {

    @Autowired
    private TreinoService treinoService;

    @GetMapping
    public ResponseEntity<List<Treino>> listarTodos() {
        List<Treino> treinos = treinoService.listarTodos();
        return ResponseEntity.ok(treinos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Treino> buscarPorId(@PathVariable Long id) {
        Treino treino = treinoService.buscarPorId(id);
        return ResponseEntity.ok(treino);
    }

    // GET /api/treinos/data?data=2024-04-20
    @GetMapping("/data")
    public ResponseEntity<List<Treino>> buscarPorData(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        List<Treino> treinos = treinoService.buscarPorData(data);
        return ResponseEntity.ok(treinos);
    }

    @PostMapping
    public ResponseEntity<Treino> registrar(@Valid @RequestBody Treino treino) {
        Treino registrado = treinoService.registrar(treino);
        return ResponseEntity.status(HttpStatus.CREATED).body(registrado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Treino> atualizar(@PathVariable Long id, @Valid @RequestBody Treino treino) {
        Treino atualizado = treinoService.atualizar(id, treino);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        treinoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
