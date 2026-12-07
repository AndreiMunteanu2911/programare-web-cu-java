
package ro.example.lab9.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ro.example.lab9.model.Event;
import ro.example.lab9.model.EventStatus;
import ro.example.lab9.repository.EventJpaRepository;

@Service
public class RequiresNewEventService {

    private final EventJpaRepository eventRepository;

    public RequiresNewEventService(
            EventJpaRepository eventRepository) {
        this.eventRepository = eventRepository;
    }


    // Bonus: Transaction Propagation

    // DONE 5.1: Change the transaction propagation to REQUIRES_NEW.
    // The inner transaction should commit independently,
    // even if the outer transaction rolls back.
    //
    // Hint: @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void createInnerEvent() {

        Event event = new Event();
        event.setName("Bonus Inner Event");
        event.setCategory("Transactions");
        event.setStatus(EventStatus.PLANNED);

        eventRepository.saveAndFlush(event);
    }
}
