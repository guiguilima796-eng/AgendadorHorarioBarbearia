package com.agendadorHorario.guigol.AgendadorDeHorario.model;

public enum Servico {
    CORTE_DE_CABELO("Corte de Cabelo",30),
    BARBA("Barba",30),
    CORTE_DE_CABELO_E_BARBA("Corte de Cabelo e Barba",60);

    private final String descricao;
    private final int duracao;

    Servico(String descricao, int duracao) {
        this.descricao = descricao;
        this.duracao = duracao;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getDuracao() {
        return duracao;
    }
}
