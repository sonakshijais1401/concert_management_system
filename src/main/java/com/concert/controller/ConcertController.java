package com.concert.controller;

import com.concert.model.Booking;
import com.concert.model.Concert;
import com.concert.service.ConcertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ConcertController {

    @Autowired
    private ConcertService concertService;

    // GET all concerts
    @GetMapping("/concerts")
    public List<Concert> getAllConcerts() {
        return concertService.getAllConcerts();
    }

    // POST add concert
    @PostMapping("/concerts")
    public Concert addConcert(@RequestBody Concert concert) {
        return concertService.addConcert(concert);
    }

    // DELETE concert
    @DeleteMapping("/concerts/{id}")
    public String deleteConcert(@PathVariable Long id) {
        concertService.deleteConcert(id);
        return "Concert deleted successfully";
    }

    // POST book seats
    @PostMapping("/concerts/{id}/book")
    public String bookConcert(@PathVariable Long id, @RequestBody Booking booking) {
        return concertService.bookSeats(id, booking);
    }

    // GET all bookings
    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return concertService.getAllBookings();
    }
}
