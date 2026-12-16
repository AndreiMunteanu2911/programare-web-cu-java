
package ro.example.lab10.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import ro.example.lab10.model.Event;
import ro.example.lab10.service.EventService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// =========================================================
// EXERCISE 3 - CONTROLLER TESTING WITH MOCKMVC
// =========================================================

// TODO 3.1: Use @WebMvcTest to load only
// the EventRestController and Spring MVC components.
class EventControllerTest {

    // TODO 3.2: Inject the MockMvc bean using @Autowired.
    private MockMvc mockMvc;

    // TODO 3.3: Use @MockitoBean to provide
    // a mocked EventService in the Spring context.
    private EventService eventService;


    @Test
    void getAllEvents_returns200AndJsonArray() throws Exception {
        // ARRANGE
        Event event = new Event();
        event.setId(1L);
        event.setName("Java Conference");
        event.setCategory("Technology");

        // TODO 3.4: Configure getAllEvents()
        // to return a list containing this event.
        // Hint: when(...).thenReturn(List.of(...))


        // ACT + ASSERT
        // TODO 3.5: Use MockMvc to perform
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


        // TODO 3.6: Verify that getAllEvents()
        // was called on the mocked service.


        fail("TODO: Complete the get all events controller test");
    }


    @Test
    void getEventById_whenExists_returns200() throws Exception {
        // ARRANGE
        Event event = new Event();
        event.setId(5L);
        event.setName("Spring Workshop");
        event.setCategory("Technology");

        // TODO 3.7: Configure getEventById(5L)
        // to return this event.


        // ACT + ASSERT
        // TODO 3.8: Perform GET /api/events/5.
        //
        // Verify:
        // - HTTP status is 200 OK.
        // - JSON field "id" equals 5.
        // - JSON field "name" equals "Spring Workshop".


        // TODO 3.9: Verify that getEventById(5L)
        // was called on the mocked service.


        fail("TODO: Complete the get event by ID controller test");
    }
}
