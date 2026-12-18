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

public class NotificationService {

    private List<Observer> observers = new ArrayList<>();

    private List<Notification> notifications = new ArrayList<>();

    // Register an observer
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    // Remove an observer
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    // Send notification to all observers
    public void sendNotification(String message) {

        Notification notification = new Notification(message);

        notifications.add(notification);

        for (Observer observer : observers) {
            observer.update(notification);
        }
    }

    // Retrieve all notifications
    public List<Notification> getAllNotifications() {
        return notifications;
    }
}

