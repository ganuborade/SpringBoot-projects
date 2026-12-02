package com.dao;


import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import com.entity.Flight;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class FlightDao {

	@PersistenceContext
    private EntityManager entityManager;

    // Get Hibernate Session
    private Session getSession() {
        return entityManager.unwrap(Session.class);
    }

    
 // INSERT
    public void saveFlight(Flight flight) {
        getSession().persist(flight);
    }


    
    
}

