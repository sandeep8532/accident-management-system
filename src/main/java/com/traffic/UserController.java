
package com.traffic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Endpoint to create a new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    // Endpoint to get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Endpoint to update a user's location
    @PutMapping("/{id}/location")
    public ResponseEntity<User> updateUserLocation(@PathVariable Long id, @RequestBody LocationUpdateRequest locationUpdate) {
        Optional<User> userOptional = userRepository.findById(id);
        if (!userOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        User user = userOptional.get();
        // Update the latitude and longitude from the request
        user.setLatitude(locationUpdate.getLatitude());
        user.setLongitude(locationUpdate.getLongitude());
        user.setLastKnownLocationName(locationUpdate.getLocationName());
        userRepository.save(user);

        return ResponseEntity.ok(user);
    }

    // Helper class for the location update request body
    private static class LocationUpdateRequest {
        private double latitude;
        private double longitude;
        private String locationName;

        public double getLatitude() { return latitude; }
        public void setLatitude(double latitude) { this.latitude = latitude; }
        public double getLongitude() { return longitude; }
        public void setLongitude(double longitude) { this.longitude = longitude; }
        public String getLocationName() { return locationName; }
        public void setLocationName(String locationName) { this.locationName = locationName; }
    }
}
