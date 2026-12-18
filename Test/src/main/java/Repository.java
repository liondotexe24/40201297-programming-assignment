/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nnasreen
 */

import java.util.ArrayList;
import java.util.List;

public class Repository {

    // Store events and users
    private List<Event> events;
    private List<User> users;

    // Constructor
    public Repository() {
        events = new ArrayList<>();
        users = new ArrayList<>();
    }

    // Add an event
    public void addEvent(Event event) {
        events.add(event);
    }

    // Retrieve all events
    public List<Event> getAllEvents() {
        return events;
    }

    // Remove an event
    public void removeEvent(Event event) {
        events.remove(event);
    }

    // Add a user
    public void addUser(User user) {
        users.add(user);
    }

    // Retrieve all users
    public List<User> getAllUsers() {
        return users;
    }

    // Remove a user
    public void removeUser(User user) {
        users.remove(user);
    }
}
