package com.agendadorHorario.guigol.AgendadorDeHorario.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

public class Agendamento {
    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "barbeiro")
    private Barbeiro barbeiro;
    @Column(name = "cliente_nome")
    private String clienteNome;
    private String clienteTelefone;
    private String servico;
    private LocalDateTime horarioInicio;
    private LocalDateTime horarioFim;
    private Status status;

}
