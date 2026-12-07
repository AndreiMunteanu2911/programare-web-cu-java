
package ro.example.lab8.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "organizers")
public class Organizer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    // DONE Ex 3.1: Configure a One-to-Many relationship
    // between Organizer and Event.
    //
    // One organizer can organize multiple events.
    // The relationship is owned by the "organizer"
    // field in the Event entity.
    //
    // Replace @Transient with the appropriate JPA
    // relationship annotation and mappedBy attribute.
    @OneToMany(mappedBy = "organizer")
    @JsonIgnore
    private List<Event> events = new ArrayList<>();

    public Organizer() {
    }

    public Organizer(String name) {
        this.name = name;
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

    public List<Event> getEvents() {
        return events;
    }

    public void setEvents(List<Event> events) {
        this.events = events;
    }
}
