
package ro.example.lab10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab10.model.Organizer;

public interface OrganizerJpaRepository extends JpaRepository<Organizer, Long> {
}
