package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.Auction;
@Repository
public interface AuctionRepository extends JpaRepository<Auction, Integer>{

}
