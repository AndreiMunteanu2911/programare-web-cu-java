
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

    // DONE 1.1: Declare a derived query method to find events
    // by category, ignoring case.
    List<Event> findByCategoryIgnoreCase(String category);

    // DONE 1.2: Declare a derived query method to find events
    // by category (ignoring case) AND status.
    List<Event> findByCategoryIgnoreCaseAndStatus(String category, EventStatus status);

    // Exercise 2.1: JPQL - Search events by name

    // DONE 2.1: Write a complete JPQL query using @Query.
    // Find events whose names contain the given keyword,
    // ignoring case.
    // Hint: LOWER(), LIKE, CONCAT().

    @Query("""
            SELECT e FROM Event e
            WHERE LOWER(e.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<Event> searchByName(@Param("keyword") String keyword);


    // Exercise 2.2: Native SQL - Count events by category

    // DONE 2.2: Write a native SQL query using @Query.
    // Count the events belonging to the given category,
    // ignoring uppercase/lowercase differences.
    //
    // Hint: COUNT(*), LOWER(), nativeQuery = true.

    @Query(value = """
            SELECT COUNT(*) FROM events
            WHERE LOWER(category) = LOWER(:category)
            """, nativeQuery = true)
    long countEventsByCategory(
            @Param("category") String category
    );


    // Exercise 3: @Modifying - Update event status

    // DONE 3.1: Add the annotation required to execute
    // a JPQL UPDATE query.
    // Hint: Use @Modifying(clearAutomatically = true).

    @Modifying(clearAutomatically = true)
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
