
package com.traffic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/accidents")
public class AccidentController {

    @Autowired
    private AccidentRepository accidentRepository;

    @Autowired
    private NotificationService notificationService;

    // Endpoint to get all accidents
    @GetMapping
    public List<Accident> getAllAccidents() {
        return accidentRepository.findAll();
    }

    // Endpoint to report a new accident
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Accident reportAccident(@RequestBody Accident accident) {
        accident.setTime(new Date());
        Accident savedAccident = accidentRepository.save(accident);

        // After saving the accident, notify only the nearby users
        notificationService.notifyNearbyUsers(savedAccident);

        return savedAccident;
    }
}
