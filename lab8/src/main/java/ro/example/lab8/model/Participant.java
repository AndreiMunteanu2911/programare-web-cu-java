
package ro.example.lab8.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "participants")
public class Participant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 150)
    private String email;

    // DONE Ex 5.1 (BONUS): Configure a Many-to-Many relationship
    // between Participant and Event.
    //
    // A participant can attend multiple events.
    // An event can have multiple participants.
    //
    // The Event entity owns the relationship through
    // its "participants" field.
    //
    // Replace @Transient with the appropriate JPA
    // annotation and mappedBy attribute.
    @ManyToMany(mappedBy = "participants")
    @JsonIgnore
    private Set<Event> events = new HashSet<>();

    public Participant() {
    }

    public Participant(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Event> getEvents() {
        return events;
    }

    public void setEvents(Set<Event> events) {
        this.events = events;
    }
}
