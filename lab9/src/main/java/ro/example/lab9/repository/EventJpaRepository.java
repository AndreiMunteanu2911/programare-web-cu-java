
package ro.example.lab9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.example.lab9.model.Event;
import ro.example.lab9.model.EventStatus;

import java.util.List;

public interface EventJpaRepository extends JpaRepository<Event, Long> {


    // Exercise 1: Derived Query Methods

    // TODO 1.1: Declare a derived query method to find events
    // by category, ignoring case.

    // TODO 1.2: Declare a derived query method to find events
    // by category (ignoring case) AND status.

    // Exercise 2.1: JPQL - Search events by name

    // TODO 2.1: Write a complete JPQL query using @Query.
    // Find events whose names contain the given keyword,
    // ignoring case.
    // Hint: LOWER(), LIKE, CONCAT().

    List<Event> searchByName(@Param("keyword") String keyword);


    // Exercise 2.2: Native SQL - Count events by category

    // TODO 2.2: Write a native SQL query using @Query.
    // Count the events belonging to the given category,
    // ignoring uppercase/lowercase differences.
    //
    // Hint: COUNT(*), LOWER(), nativeQuery = true.

    long countEventsByCategory(
            @Param("category") String category
    );


    // Exercise 3: @Modifying - Update event status

    // TODO 3.1: Add the annotation required to execute
    // a JPQL UPDATE query.
    // Hint: Use @Modifying(clearAutomatically = true).

    @Query("""
            UPDATE Event e
            SET e.status = :newStatus
            WHERE e.id = :id
              AND e.status = :oldStatus
            """)
    int updateEventStatus(
            @Param("id") Long id,
            @Param("oldStatus") EventStatus oldStatus,
            @Param("newStatus") EventStatus newStatus
    );

}
