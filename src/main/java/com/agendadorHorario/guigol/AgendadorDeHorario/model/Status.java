package com.agendadorHorario.guigol.AgendadorDeHorario.model;

public enum Status {
    AGENDADO("Agendado"),
    CANCELADO("Cancelado");

    private final String descricao;

    Status(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
