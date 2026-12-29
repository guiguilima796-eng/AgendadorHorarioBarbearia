package com.agendadorHorario.guigol.AgendadorDeHorario.repository;

import com.agendadorHorario.guigol.AgendadorDeHorario.model.Barbeiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public  interface BarbeiroReposiitory extends JpaRepository<Barbeiro, Long> {

}
