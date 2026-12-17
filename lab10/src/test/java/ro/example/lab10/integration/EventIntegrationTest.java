
package ro.example.lab10.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import ro.example.lab10.model.Event;
import ro.example.lab10.model.EventStatus;
import ro.example.lab10.repository.EventJpaRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// =========================================================
// EXERCISE 4 - INTEGRATION TESTING WITH SPRING BOOT AND H2
// =========================================================

// @SpringBootTest loads the application context.
// @AutoConfigureMockMvc configures MockMvc for HTTP testing.
// @ActiveProfiles("test") activates the H2 test configuration.
// @Transactional rolls back changes after each test.

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class EventIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EventJpaRepository eventRepository;

    @Test
    void getEventById_whenPersisted_returnsEvent() throws Exception {
        // ARRANGE
        Event event = new Event();
        event.setName("Integration Workshop");
        event.setCategory("Technology");
        event.setStatus(EventStatus.PLANNED);

        // DONE 4.1: Save the event in H2 using
        // eventRepository.saveAndFlush(...).
        // Store the returned entity to access its generated ID.
        Event savedEvent = eventRepository.saveAndFlush(event);

        // ACT + ASSERT
        // DONE 4.2: Use MockMvc to perform
        // GET /api/events/{id} with the saved event ID.
        //
        // Verify:
        // - HTTP status is 200 OK.
        // - The returned JSON contains the saved event ID.
        // - The event name is "Integration Workshop".
        mockMvc.perform(get("/api/events/{id}", savedEvent.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedEvent.getId()))
                .andExpect(jsonPath("$.name").value("Integration Workshop"));
    }

    @Test
    void createEvent_whenValid_persistsEvent() throws Exception {
        // ARRANGE
        String json = """
                {
                    "name": "New Integration Event",
                    "category": "Technology",
                    "status": "PLANNED"
                }
                """;

        // DONE 4.3: Use MockMvc to perform
        // POST /api/events.
        //
        // Send the JSON request body with
        // content type application/json.
        //
        // Verify that the HTTP response is successful.
        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated());

        // DONE 4.4: Check the real repository
        // to verify that an event named
        // "New Integration Event" was persisted.
        //
        // Hint:
        // eventRepository.findAll()
        //                .stream()
        //                .anyMatch(...)
        //
        // Use assertTrue(...) to verify the result.
        assertTrue(eventRepository.findAll().stream()
                .anyMatch(event -> "New Integration Event".equals(event.getName())));
    }
}
