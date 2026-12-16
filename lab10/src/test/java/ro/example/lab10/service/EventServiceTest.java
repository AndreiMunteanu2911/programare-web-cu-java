package ro.example.lab10.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import ro.example.lab10.model.Event;
import ro.example.lab10.repository.EventJpaRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventServiceTest {

    // TODO 1.1: Use @Mock to create a mock EventJpaRepository.
    private EventJpaRepository eventRepository;

    // TODO 1.2: Use @InjectMocks to inject the mocked
    // repository into EventService.
    private EventService eventService;


    // =========================================================
    // EXERCISE 1 - UNIT TESTING WITH JUNIT 5 AND MOCKITO
    // =========================================================

    @Test
    void getEventById_whenEventExists_returnsEvent() {
        // ARRANGE
        Event event = new Event();
        event.setId(5L);
        event.setName("Spring Workshop");

        // TODO 1.3: Configure findById(5L) to return
        // Optional.of(event).
        // Hint: when(...).thenReturn(...)


        // ACT
        // TODO 1.4: Call eventService.getEventById(5L)
        // and store the result.


        // ASSERT
        // TODO 1.5: Verify that the returned event
        // has ID 5 and name "Spring Workshop".
        // Hint: assertEquals(...)


        // TODO 1.6: Verify that findById(5L)
        // was called on the repository.


        fail("TODO: Complete the successful lookup test");
    }

    @Test
    void getEventById_whenEventDoesNotExist_throwsException() {
        // ARRANGE
        // TODO 1.7: Configure findById(99L)
        // to return Optional.empty().


        // ACT + ASSERT
        // TODO 1.8: Verify that calling
        // eventService.getEventById(99L)
        // throws EventNotFoundException.
        // Hint: assertThrows(...)


        fail("TODO: Complete the exception test");
    }


    // =========================================================
    // EXERCISE 2 - MOCKING AND INTERACTION VERIFICATION
    // =========================================================

    @Test
    void addEvent_whenValid_savesEvent() {
        // ARRANGE
        Event event = new Event();
        event.setName("Java Conference");
        event.setCategory("Technology");

        // TODO 2.1: Configure repository.save(event)
        // to return the same event.


        // ACT
        // TODO 2.2: Call eventService.addEvent(event)
        // and store the returned event.


        // ASSERT
        // TODO 2.3: Verify that the result is not null
        // and has the expected name.


        // TODO 2.4: Verify that save(event)
        // was called exactly once.
        // Hint: verify(..., times(1))


        fail("TODO: Complete the add event test");
    }

    @Test
    void deleteEvent_whenEventExists_deletesEvent() {
        // ARRANGE
        Long eventId = 5L;

        // TODO 2.5: Configure existsById(eventId)
        // to return true.


        // ACT
        // TODO 2.6: Call eventService.deleteEvent(eventId)
        // and store the boolean result.


        // ASSERT
        // TODO 2.7: Verify that the result is true.


        // TODO 2.8: Verify that deleteById(eventId)
        // was called exactly once.


        fail("TODO: Complete the existing event deletion test");
    }

    @Test
    void deleteEvent_whenEventDoesNotExist_doesNotDelete() {
        // ARRANGE
        Long eventId = 99L;

        // TODO 2.9: Configure existsById(eventId)
        // to return false.


        // ACT
        // TODO 2.10: Call eventService.deleteEvent(eventId)
        // and store the boolean result.


        // ASSERT
        // TODO 2.11: Verify that the result is false.


        // TODO 2.12: Verify that deleteById(eventId)
        // was NEVER called.
        // Hint: verify(..., never())


        fail("TODO: Complete the nonexistent event deletion test");
    }
}
