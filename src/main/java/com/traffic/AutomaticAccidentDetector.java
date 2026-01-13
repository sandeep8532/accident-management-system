
package com.traffic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Random;

@Component
public class AutomaticAccidentDetector {

    @Autowired
    private AccidentRepository accidentRepository;

    @Autowired
    private NotificationService notificationService;

    // Added more named locations for Dharwad
    private static final NamedLocation[] DHARWAD_LOCATIONS = {
        new NamedLocation("Jubilee Circle", 15.4599, 75.0078),
        new NamedLocation("Sattur", 15.4815, 75.0295),
        new NamedLocation("Navalur", 15.4186, 75.0233),
        new NamedLocation("SDM Hospital", 15.4750, 74.9994),
        new NamedLocation("Court Circle", 15.4513, 75.0116),
        new NamedLocation("KCD Circle", 15.4655, 75.0099),
        new NamedLocation("Vidyagiri", 15.4710, 75.0180),
        new NamedLocation("Toll Naka", 15.4055, 75.0250),
        new NamedLocation("Gandhi Nagar", 15.4450, 75.0150),
        new NamedLocation("Malmaddi", 15.4550, 75.0050)
    };

    private final Random random = new Random();
    private final String[] descriptions = {"Heavy Traffic Jam Detected", "Cattle on Road", "Road Blockage Reported", "Pothole Reported", "Water Logging"};

    @Scheduled(fixedRate = 20000) // Run every 20 seconds
    public void checkForAccidents() {
        System.out.println("--- [Scheduler] Checking for new incidents in Dharwad... ---");

        if (random.nextInt(3) == 0) {
            System.out.println("--- [Scheduler] Incident DETECTED! ---");

            NamedLocation randomNamedLocation = DHARWAD_LOCATIONS[random.nextInt(DHARWAD_LOCATIONS.length)];
            
            double lat = randomNamedLocation.getLatitude() + (random.nextDouble() - 0.5) * 0.03;
            double lon = randomNamedLocation.getLongitude() + (random.nextDouble() - 0.5) * 0.03;
            String description = descriptions[random.nextInt(descriptions.length)];
            Accident newAccident = new Accident(lat, lon, randomNamedLocation.getName(), description);

            Accident savedAccident = accidentRepository.save(newAccident);
            System.out.println("[Scheduler] Saved new accident to database: " + savedAccident.getDescription() + " at " + savedAccident.getLocationName());

            notificationService.notifyNearbyUsers(savedAccident);
        } else {
            System.out.println("--- [Scheduler] No new incidents detected. ---");
        }
    }

    private static class NamedLocation {
        private final String name;
        private final double latitude;
        private final double longitude;

        public NamedLocation(String name, double latitude, double longitude) {
            this.name = name;
            this.latitude = latitude;
            this.longitude = longitude;
        }
        public String getName() { return name; }
        public double getLatitude() { return latitude; }
        public double getLongitude() { return longitude; }
    }
}
