
package com.example.superstore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.superstore.model.TimeSlot;
import com.example.superstore.service.TimeSlotService;

@RestController
@RequestMapping("/events/{eventId}/timeslots")
public class TimeSlotController {

	
	@Autowired
	TimeSlotService timeSlotService;
	
    @PostMapping
    public TimeSlot createTimeSlot(@RequestBody TimeSlot timeslot, @PathVariable Long eventId ) {
        return timeSlotService.createTimeSlot(timeslot, eventId);
    }
    
    
    @GetMapping
    public List<TimeSlot> getTimeSlotsByEvent(@PathVariable Long eventId){
    return timeSlotService.getTimeSlotsByEvent(eventId);
}
    
}
