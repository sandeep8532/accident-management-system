
package com.traffic;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "USERS")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private double latitude;
    private double longitude;
    private String lastKnownLocationName;

    public User() {
    }

    public User(String username, double latitude, double longitude, String lastKnownLocationName) {
        this.username = username;
        this.latitude = latitude;
        this.longitude = longitude;
        this.lastKnownLocationName = lastKnownLocationName;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public String getLastKnownLocationName() { return lastKnownLocationName; }
    public void setLastKnownLocationName(String lastKnownLocationName) { this.lastKnownLocationName = lastKnownLocationName; }
}
