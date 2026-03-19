package com.travel.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.travel.backend.entity.Booking;
import com.travel.backend.repository.BookingRepository;

@Service
public class BookingService {
	
	private final BookingRepository repo;
	
	public BookingService(BookingRepository repo)
	{
		this.repo =repo;
	}
	public Booking save(Booking booking)
	{
		return repo.save(booking);
	}
	public List<Booking> getAll()
	{
		return repo.findAll();
	}
	public void delete(Long id)
	{
		repo.deleteById(id);
	}

}
