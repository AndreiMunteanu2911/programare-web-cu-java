
package ro.example.lab8.model;

import jakarta.persistence.*;

@Entity
@Table(name = "event_details")
public class EventDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String location;

    @Column(length = 500)
    private String description;

    // DONE Ex 4.1: Configure a One-to-One relationship
    // between EventDetails and Event.
    //
    // Each EventDetails record belongs to exactly one Event.
    // Replace @ManyToOne with the correct JPA annotation.
    @OneToOne(optional = false)

    // DONE Ex 4.2: Configure the foreign key column "event_id"
    // so that it is NOT NULL and UNIQUE.
    // The UNIQUE constraint ensures that an event
    // cannot have multiple EventDetails records.
    @JoinColumn(name = "event_id", nullable = false, unique = true)
    private Event event;

    public EventDetails() {
    }

    public EventDetails(
            String location,
            String description,
            Event event
    ) {
        this.location = location;
        this.description = description;
        this.event = event;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }
}
