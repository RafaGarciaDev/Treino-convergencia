package com.treinoapi.repository;

import com.treinoapi.model.Treino;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;

// simulando um banco com Map em memória por enquanto
@Repository
public class TreinoRepository {

    private final Map<Long, Treino> treinos = new LinkedHashMap<>();
    private Long proximoId = 1L;

    public TreinoRepository() {
        // dados de exemplo pra não ficar vazio
        salvar(new Treino(null, "Supino reto", "peito", 4, 10, 60.0, LocalDate.of(2024, 4, 20)));
        salvar(new Treino(null, "Agachamento livre", "perna", 4, 12, 80.0, LocalDate.of(2024, 4, 20)));
        salvar(new Treino(null, "Puxada frontal", "costas", 3, 12, 55.0, LocalDate.of(2024, 4, 22)));
        salvar(new Treino(null, "Desenvolvimento", "ombro", 3, 10, 30.0, LocalDate.of(2024, 4, 22)));
        salvar(new Treino(null, "Rosca direta", "bíceps", 3, 12, 20.0, LocalDate.of(2024, 4, 24)));
    }

    public List<Treino> buscarTodos() {
        return new ArrayList<>(treinos.values());
    }

    public Optional<Treino> buscarPorId(Long id) {
        return Optional.ofNullable(treinos.get(id));
    }

    public List<Treino> buscarPorData(LocalDate data) {
        List<Treino> resultado = new ArrayList<>();
        for (Treino t : treinos.values()) {
            if (data.equals(t.getData())) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    public Treino salvar(Treino treino) {
        if (treino.getId() == null) {
            treino.setId(proximoId);
            proximoId++;
        }
        treinos.put(treino.getId(), treino);
        return treino;
    }

    public boolean deletar(Long id) {
        // TODO: futuramente pode ser interessante manter histórico em vez de deletar
        return treinos.remove(id) != null;
    }

    public boolean existePorId(Long id) {
        return treinos.containsKey(id);
    }
}
