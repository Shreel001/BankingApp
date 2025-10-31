package com.bankingApp.shared_events_library;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Event published by the Authentication Service when a new user successfully registers.
 * This event contract is shared across all microservices (producers and consumers).
 */
@Data // Generates getters, setters, toString, hashCode, and equals methods
@NoArgsConstructor // Generates a no-argument constructor (required for JSON deserialization)
@AllArgsConstructor // Generates a constructor with all fields (useful for producing the event)
public class UserRegisteredEvent {

    // User identifier (often the primary key ID, but using username for simplicity here)
    private String username;

    // User's email address
    private String email;

    // Timestamp when the event occurred (good practice for all events)
    private long timestamp = System.currentTimeMillis();

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
