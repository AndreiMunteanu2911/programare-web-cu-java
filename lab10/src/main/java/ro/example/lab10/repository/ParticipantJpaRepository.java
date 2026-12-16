package ro.example.lab10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab10.model.Participant;

public interface ParticipantJpaRepository
        extends JpaRepository<Participant, Long> {
}
