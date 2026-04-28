package com.treinoapi.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class Treino {

    private Long id;

    @NotBlank(message = "O nome do exercício é obrigatório")
    private String exercicio;

    // ex: peito, costas, perna, ombro...
    private String grupoMuscular;

    @NotNull(message = "Informe o número de séries")
    @Min(value = 1, message = "Precisa ter pelo menos 1 série")
    private Integer series;

    @NotNull(message = "Informe o número de repetições")
    @Min(value = 1, message = "Precisa ter pelo menos 1 repetição")
    private Integer repeticoes;

    // peso em kg, pode ser null se for exercício com peso corporal
    private Double cargaKg;

    private LocalDate data;

    private String observacao;

    public Treino() {}

    public Treino(Long id, String exercicio, String grupoMuscular,
                  Integer series, Integer repeticoes, Double cargaKg, LocalDate data) {
        this.id = id;
        this.exercicio = exercicio;
        this.grupoMuscular = grupoMuscular;
        this.series = series;
        this.repeticoes = repeticoes;
        this.cargaKg = cargaKg;
        this.data = data;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getExercicio() { return exercicio; }
    public void setExercicio(String exercicio) { this.exercicio = exercicio; }

    public String getGrupoMuscular() { return grupoMuscular; }
    public void setGrupoMuscular(String grupoMuscular) { this.grupoMuscular = grupoMuscular; }

    public Integer getSeries() { return series; }
    public void setSeries(Integer series) { this.series = series; }

    public Integer getRepeticoes() { return repeticoes; }
    public void setRepeticoes(Integer repeticoes) { this.repeticoes = repeticoes; }

    public Double getCargaKg() { return cargaKg; }
    public void setCargaKg(Double cargaKg) { this.cargaKg = cargaKg; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}
