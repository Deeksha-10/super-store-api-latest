
package com.example.superstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.superstore.model.Registration;
import com.example.superstore.service.RegistrationService;

@RestController
@RequestMapping("/register")
public class RegistrationController {

   @Autowired
	private RegistrationService registrationService;
	
	@PostMapping
    public Registration registerParticipant(@RequestBody Registration registration, @RequestParam Long timeSlotId) {
        return registrationService.registerParticipant(registration, timeSlotId);
    }
}
