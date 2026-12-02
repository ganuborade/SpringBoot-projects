package com.service;



import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dao.FlightDao;
import com.entity.Flight;

@Service
public class FlightService {

    private final FlightDao flightDao;

    public FlightService(FlightDao flightDao) {
        this.flightDao = flightDao;
    }

    @Transactional
    public void saveFlight(Flight flight) {
        flightDao.saveFlight(flight);
    }

    
}
