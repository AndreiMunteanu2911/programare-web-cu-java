package ro.example.lab10.exception;

public class EventNotFoundException extends RuntimeException {

    public EventNotFoundException(Long id) {
        super("Event with ID " + id + " was not found");
    }
}