package com.concert.service;

import com.concert.model.Booking;
import com.concert.model.Concert;
import com.concert.repository.BookingRepository;
import com.concert.repository.ConcertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConcertService {

    @Autowired
    private ConcertRepository concertRepository;

    @Autowired
    private BookingRepository bookingRepository;

    // Concert CRUD
    public List<Concert> getAllConcerts() {
        return concertRepository.findAll();
    }

    public Optional<Concert> getConcertById(Long id) {
        return concertRepository.findById(id);
    }

    public Concert addConcert(Concert concert) {
        return concertRepository.save(concert);
    }

    public void deleteConcert(Long id) {
        concertRepository.deleteById(id);
    }

    // Booking
    public String bookSeats(Long concertId, Booking booking) {
        Optional<Concert> optional = concertRepository.findById(concertId);
        if (optional.isEmpty()) return "Concert not found";

        Concert concert = optional.get();
        if (concert.getAvailableSeats() < booking.getNumberOfSeats()) {
            return "Not enough seats available";
        }

        concert.setAvailableSeats(concert.getAvailableSeats() - booking.getNumberOfSeats());
        concertRepository.save(concert);
        booking.setConcert(concert);
        bookingRepository.save(booking);
        return "Booking successful!";
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}
