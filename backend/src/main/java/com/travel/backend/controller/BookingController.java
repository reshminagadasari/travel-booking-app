package com.travel.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travel.backend.entity.Booking;
import com.travel.backend.service.BookingService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/bookings")

public class BookingController {
	
	private final BookingService service;
	
	public BookingController(BookingService service)
	{
		this.service=service;
	}
	
	@PostMapping
	public Booking createBooking(@RequestBody Booking booking)
	{
		return service.save(booking);
	}
	@GetMapping
	public List<Booking> getAllBookings()
	{
		return service.getAll();
	}
    @DeleteMapping("/{id}")
    public void deleteBooking(@PathVariable Long id)
    {
    	service.delete(id);
    }
}
