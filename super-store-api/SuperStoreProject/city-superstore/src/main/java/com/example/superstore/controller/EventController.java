
package com.example.superstore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.superstore.model.Event;
import com.example.superstore.service.EventService;

@RestController
@RequestMapping("/events")
public class EventController {

	@Autowired
	private EventService eventService;

	@PostMapping
	public Event createEvent(@RequestBody Event event, @RequestParam String code) {
		return eventService.createEvent(event, code);
	}

	@GetMapping
	public List<Event> getEventByStore(@RequestParam String code) {
		return eventService.getEventsByStore(code);
	}
}
