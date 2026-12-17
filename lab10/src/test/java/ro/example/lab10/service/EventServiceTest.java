package ro.example.lab10.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import ro.example.lab10.exception.EventNotFoundException;
import ro.example.lab10.model.Event;
import ro.example.lab10.repository.EventJpaRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventServiceTest {

    // DONE 1.1: Use @Mock to create a mock EventJpaRepository.
    @Mock
    private EventJpaRepository eventRepository;

    // DONE 1.2: Use @InjectMocks to inject the mocked
    // repository into EventService.
    @InjectMocks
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

        // DONE 1.3: Configure findById(5L) to return
        // Optional.of(event).
        // Hint: when(...).thenReturn(...)
        when(eventRepository.findById(5L)).thenReturn(Optional.of(event));

        // ACT
        // DONE 1.4: Call eventService.getEventById(5L)
        // and store the result.
        Event result = eventService.getEventById(5L);

        // ASSERT
        // DONE 1.5: Verify that the returned event
        // has ID 5 and name "Spring Workshop".
        // Hint: assertEquals(...)
        assertEquals(5L, result.getId());
        assertEquals("Spring Workshop", result.getName());

        // DONE 1.6: Verify that findById(5L)
        // was called on the repository.
        verify(eventRepository).findById(5L);
    }

    @Test
    void getEventById_whenEventDoesNotExist_throwsException() {
        // ARRANGE
        // DONE 1.7: Configure findById(99L)
        // to return Optional.empty().
        when(eventRepository.findById(99L)).thenReturn(Optional.empty());

        // ACT + ASSERT
        // DONE 1.8: Verify that calling
        // eventService.getEventById(99L)
        // throws EventNotFoundException.
        // Hint: assertThrows(...)
        assertThrows(EventNotFoundException.class, () -> eventService.getEventById(99L));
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

        // DONE 2.1: Configure repository.save(event)
        // to return the same event.
        when(eventRepository.save(event)).thenReturn(event);

        // ACT
        // DONE 2.2: Call eventService.addEvent(event)
        // and store the returned event.
        Event result = eventService.addEvent(event);

        // ASSERT
        // DONE 2.3: Verify that the result is not null
        // and has the expected name.
        assertNotNull(result);
        assertEquals("Java Conference", result.getName());

        // DONE 2.4: Verify that save(event)
        // was called exactly once.
        // Hint: verify(..., times(1))
        verify(eventRepository, times(1)).save(event);
    }

    @Test
    void deleteEvent_whenEventExists_deletesEvent() {
        // ARRANGE
        Long eventId = 5L;

        // DONE 2.5: Configure existsById(eventId)
        // to return true.
        when(eventRepository.existsById(eventId)).thenReturn(true);

        // ACT
        // DONE 2.6: Call eventService.deleteEvent(eventId)
        // and store the boolean result.
        boolean deleted = eventService.deleteEvent(eventId);

        // ASSERT
        // DONE 2.7: Verify that the result is true.
        assertTrue(deleted);

        // DONE 2.8: Verify that deleteById(eventId)
        // was called exactly once.
        verify(eventRepository, times(1)).deleteById(eventId);
    }

    @Test
    void deleteEvent_whenEventDoesNotExist_doesNotDelete() {
        // ARRANGE
        Long eventId = 99L;

        // DONE 2.9: Configure existsById(eventId)
        // to return false.
        when(eventRepository.existsById(eventId)).thenReturn(false);

        // ACT
        // DONE 2.10: Call eventService.deleteEvent(eventId)
        // and store the boolean result.
        boolean deleted = eventService.deleteEvent(eventId);

        // ASSERT
        // DONE 2.11: Verify that the result is false.
        assertFalse(deleted);

        // DONE 2.12: Verify that deleteById(eventId)
        // was NEVER called.
        // Hint: verify(..., never())
        verify(eventRepository, never()).deleteById(eventId);
    }
}
