# Lab 10 – Unit and Integration Testing with Spring Boot

## Overview

In this lab, we will learn how to test a Spring Boot application using **JUnit 5, Mockito, MockMvc, and Spring Boot Test**.

We will continue working with the Event Planner application developed in previous labs.

The lab covers two main categories of testing:

- **Unit Testing** – testing individual components in isolation by mocking their dependencies.
- **Integration Testing** – testing how multiple application components work together.

## Learning Objectives

By the end of this lab, you should be able to:

- Write unit tests using JUnit 5.
- Apply the Arrange–Act–Assert pattern.
- Mock dependencies using Mockito.
- Configure mock behavior with `when()` and `thenReturn()`.
- Verify method interactions using `verify()`, `times()`, and `never()`.
- Test REST controllers using `@WebMvcTest` and `MockMvc`.
- Run integration tests using `@SpringBootTest`.
- Use an H2 in-memory database for automated tests.

## Prerequisites

- Java 21
- IntelliJ IDEA
- Maven (or the provided Maven Wrapper)
- Basic knowledge of Spring Boot, REST controllers, services, repositories, and JPA

The test configuration uses an **H2 in-memory database**, so PostgreSQL is not required for running the automated tests.

## Exercise 1 – Unit Testing with JUnit 5 and Mockito

**File:** `EventServiceTest.java`

We will test the `getEventById()` method from `EventService`.

Scenarios:

1. An event exists and is successfully returned.
2. An event does not exist and an `EventNotFoundException` is thrown.

**Concepts:** `@Test`, `@ExtendWith`, `@Mock`, `@InjectMocks`, `when()`, `thenReturn()`, `assertEquals()`, `assertThrows()`.

**Tasks:** Configure the repository mock, invoke the service method, assert the result, and verify the expected behavior.

## Exercise 2 – Mocking and Interaction Verification

**File:** `EventServiceTest.java`

We will test the `addEvent()` and `deleteEvent()` operations.

Scenarios:

1. A valid event is saved.
2. An existing event is deleted.
3. A nonexistent event is not deleted.

**Concepts:** `verify()`, `times()`, `never()`, `assertTrue()`, `assertFalse()`.

**Tasks:** Configure the repository mock and verify that the expected repository methods are called (or not called).

## Exercise 3 – Controller Testing with MockMvc

**File:** `EventControllerTest.java`

We will test REST endpoints without starting a real HTTP server.

Scenarios:

1. `GET /api/events` returns HTTP 200 and a JSON array.
2. `GET /api/events/{id}` returns HTTP 200 and the requested event.

**Concepts:** `@WebMvcTest`, `@MockitoBean`, `MockMvc`, `perform()`, `andExpect()`, `status()`, `jsonPath()`.

**Tasks:** Configure the MVC test, mock the service, perform requests, and verify the HTTP responses.

## Exercise 4 – Integration Testing with Spring Boot

**File:** `EventIntegrationTest.java`

We will test the interaction between the real controller, service, repository, and database.

Scenarios:

1. Persist an event in H2 and retrieve it through the REST API.
2. Create an event through the REST API and verify that it was saved in the database.

**Concepts:** `@SpringBootTest`, `@AutoConfigureMockMvc`, `@ActiveProfiles("test")`, `@Transactional`, H2.

Unlike unit tests, these tests use real application components instead of mocked services and repositories.

## Running the Tests

Run the following commands from the `lab10` directory.

**Unit tests:**

`.\mvnw.cmd '-Dtest=EventServiceTest' test`

**Controller tests:**

`.\mvnw.cmd '-Dtest=EventControllerTest' test`

**Integration tests:**

`.\mvnw.cmd '-Dtest=EventIntegrationTest' test`

**All tests:**

`.\mvnw.cmd clean verify`

The completed solution contains 10 tests across the service, controller, integration, and application-context test classes.

## Test Configuration

The integration tests use `application-test.properties` and the `test` profile.

H2 provides an in-memory database, while Hibernate creates and drops the schema during the test lifecycle.

**Note:** Unit tests using Mockito do not require a Spring context or a database.

## TODO Checklist

- [ ] Exercise 1: Configure Mockito mocks and implement assertions.
- [ ] Exercise 2: Implement stubbing and interaction verification.
- [ ] Exercise 3: Test REST endpoints with MockMvc.
- [ ] Exercise 4: Implement integration tests with Spring Boot and H2.
- [ ] Run the complete test suite successfully.

## Key Takeaways

- Use unit tests to verify isolated business logic.
- Use Mockito to simulate dependencies.
- Use MockMvc to verify HTTP behavior without a real server.
- Use Spring Boot integration tests to verify the interaction between application components.
- Keep tests independent, readable, and repeatable.