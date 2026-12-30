package com.hotel.service.HotelService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotel.service.HotelService.entities.Hotel;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long>{

}
