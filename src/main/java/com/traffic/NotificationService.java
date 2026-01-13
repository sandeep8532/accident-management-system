
package com.traffic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final SimpMessagingTemplate messagingTemplate;
    private final UserRepository userRepository;
    private final GeoService geoService;

    private static final double NOTIFICATION_RADIUS_KM = 100.0;

    @Autowired
    public NotificationService(SimpMessagingTemplate messagingTemplate, UserRepository userRepository, GeoService geoService) {
        this.messagingTemplate = messagingTemplate;
        this.userRepository = userRepository;
        this.geoService = geoService;
    }

    public void notifyNearbyUsers(Accident accident) {
        System.out.println("--- NOTIFYING NEARBY USERS (Radius: " + NOTIFICATION_RADIUS_KM + "km) ---");
        List<User> allUsers = userRepository.findAll();

        for (User user : allUsers) {
            double distance = geoService.calculateDistance(
                accident.getLatitude(), accident.getLongitude(),
                user.getLatitude(), user.getLongitude()
            );

            if (distance <= NOTIFICATION_RADIUS_KM) {
                System.out.printf("  > User '%s' is %.2f km away. Broadcasting notification.%n", user.getUsername(), distance);
                
                // Create a payload that includes both the accident and the intended user
                AccidentNotification payload = new AccidentNotification(accident, user.getUsername());
                
                // Broadcast on one single, public topic
                messagingTemplate.convertAndSend("/topic/accidents", payload);
            }
        }
        System.out.println("--- NOTIFICATION CHECKS COMPLETE ---");
    }
}

// Helper class for the WebSocket payload
class AccidentNotification {
    private Accident accident;
    private String targetUsername;

    public AccidentNotification(Accident accident, String targetUsername) {
        this.accident = accident;
        this.targetUsername = targetUsername;
    }

    public Accident getAccident() { return accident; }
    public void setAccident(Accident accident) { this.accident = accident; }
    public String getTargetUsername() { return targetUsername; }
    public void setTargetUsername(String targetUsername) { this.targetUsername = targetUsername; }
}
