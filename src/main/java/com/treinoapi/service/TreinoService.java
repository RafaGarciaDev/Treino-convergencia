package com.treinoapi.service;

import com.treinoapi.exception.TreinoNaoEncontradoException;
import com.treinoapi.model.Treino;
import com.treinoapi.repository.TreinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TreinoService {

    @Autowired
    private TreinoRepository treinoRepository;

    public List<Treino> listarTodos() {
        return treinoRepository.buscarTodos();
    }

    public Treino buscarPorId(Long id) {
        return treinoRepository.buscarPorId(id)
                .orElseThrow(() -> new TreinoNaoEncontradoException("Treino com id " + id + " não encontrado"));
    }

    public List<Treino> buscarPorData(LocalDate data) {
        return treinoRepository.buscarPorData(data);
    }

    public Treino registrar(Treino treino) {
        treino.setId(null);

        // se não informar a data, usa hoje
        if (treino.getData() == null) {
            treino.setData(LocalDate.now());
        }

        return treinoRepository.salvar(treino);
    }

    public Treino atualizar(Long id, Treino treinoAtualizado) {
        Treino existente = buscarPorId(id);

        existente.setExercicio(treinoAtualizado.getExercicio());
        existente.setGrupoMuscular(treinoAtualizado.getGrupoMuscular());
        existente.setSeries(treinoAtualizado.getSeries());
        existente.setRepeticoes(treinoAtualizado.getRepeticoes());
        existente.setCargaKg(treinoAtualizado.getCargaKg());
        existente.setData(treinoAtualizado.getData());
        existente.setObservacao(treinoAtualizado.getObservacao());

        return treinoRepository.salvar(existente);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        treinoRepository.deletar(id);
    }
}
