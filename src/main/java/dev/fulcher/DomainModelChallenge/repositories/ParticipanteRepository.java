package dev.fulcher.DomainModelChallenge.repositories;

import dev.fulcher.DomainModelChallenge.entities.Participante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipanteRepository extends JpaRepository<Participante, Integer> {}

