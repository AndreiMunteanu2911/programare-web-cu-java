
package ro.example.lab10.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import ro.example.lab10.model.Event;
import ro.example.lab10.service.EventService;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// =========================================================
// EXERCISE 3 - CONTROLLER TESTING WITH MOCKMVC
// =========================================================

// DONE 3.1: Use @WebMvcTest to load only
// the EventRestController and Spring MVC components.
@WebMvcTest(EventRestController.class)
class EventControllerTest {

    // DONE 3.2: Inject the MockMvc bean using @Autowired.
    @Autowired
    private MockMvc mockMvc;

    // DONE 3.3: Use @MockitoBean to provide
    // a mocked EventService in the Spring context.
    @MockitoBean
    private EventService eventService;

    @Test
    void getAllEvents_returns200AndJsonArray() throws Exception {
        // ARRANGE
        Event event = new Event();
        event.setId(1L);
        event.setName("Java Conference");
        event.setCategory("Technology");

        // DONE 3.4: Configure getAllEvents()
        // to return a list containing this event.
        // Hint: when(...).thenReturn(List.of(...))
        when(eventService.getAllEvents()).thenReturn(List.of(event));

        // ACT + ASSERT
        // DONE 3.5: Use MockMvc to perform
        // GET /api/events.
        //
        // Verify:
        // - HTTP status is 200 OK.
        // - The first event has ID 1.
        // - The first event has name "Java Conference".
        //
        // Hint: mockMvc.perform(get(...))
        //       .andExpect(status().isOk())
        //       .andExpect(jsonPath(...))
        mockMvc.perform(get("/api/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Java Conference"));

        // DONE 3.6: Verify that getAllEvents()
        // was called on the mocked service.
        verify(eventService).getAllEvents();
    }

    @Test
    void getEventById_whenExists_returns200() throws Exception {
        // ARRANGE
        Event event = new Event();
        event.setId(5L);
        event.setName("Spring Workshop");
        event.setCategory("Technology");

        // DONE 3.7: Configure getEventById(5L)
        // to return this event.
        when(eventService.getEventById(5L)).thenReturn(event);

        // ACT + ASSERT
        // DONE 3.8: Perform GET /api/events/5.
        //
        // Verify:
        // - HTTP status is 200 OK.
        // - JSON field "id" equals 5.
        // - JSON field "name" equals "Spring Workshop".
        mockMvc.perform(get("/api/events/{id}", 5L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5))
                .andExpect(jsonPath("$.name").value("Spring Workshop"));

        // DONE 3.9: Verify that getEventById(5L)
        // was called on the mocked service.
        verify(eventService).getEventById(5L);
    }
}
