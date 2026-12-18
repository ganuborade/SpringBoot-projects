package com.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dto.AuctionRequest;
import com.dto.AuctionResponse;
import com.entity.Auction;
import com.repository.AuctionRepository;

@Service
public class AuctionService {

	private AuctionRepository repo;

	public AuctionService(AuctionRepository repo) {

		this.repo = repo;
	}

	public AuctionResponse insert(AuctionRequest auction) {
		Auction act = new Auction();
		act.setAuctionName(auction.auctionName());
		act.setCurrentBid(auction.currentBid());
		act.setItemName(auction.itemName());
		act.setStaratingPrice(auction.staratingPrice());
		act.setAuctionDate(auction.auctionDate());
		act.setStatus(auction.status());

		Auction savedAuction = repo.save(act);

		return new AuctionResponse(
				savedAuction.getAuctionId(),
				savedAuction.getAuctionName(),
				savedAuction.getItemName(), 
				savedAuction.getStaratingPrice(), 
				savedAuction.getCurrentBid(),
				savedAuction.getAuctionDate(), 
				savedAuction.getStatus()
				);

	}
	
	
	public AuctionResponse get(int id)
	{
		 Auction savedAuction = repo.findById(id).get();
		 return new AuctionResponse(
				    savedAuction.getAuctionId(),
					savedAuction.getAuctionName(),
					savedAuction.getItemName(), 
					savedAuction.getStaratingPrice(), 
					savedAuction.getCurrentBid(),
					savedAuction.getAuctionDate(), 
					savedAuction.getStatus()
					);
	}

	public Page<AuctionResponse> findAll(Pageable pageable) {
	    
	    Page<Auction> auctionPage = repo.findAll(pageable);

	    // 2. Convert the current page's entities into DTOs using a standard loop
	    List<AuctionResponse> responseList = new ArrayList<>();
	    for (Auction auction : auctionPage.getContent()) {
	        responseList.add(mapToResponse(auction));
	    }

	    // 3. Wrap the list, pageable, and total element count into a PageImpl
	    return new PageImpl<>(responseList, pageable, auctionPage.getTotalElements());
	}

    // Helper method to avoid repeating the mapping code
    private AuctionResponse mapToResponse(Auction auction) {
        return new AuctionResponse(
            auction.getAuctionId(),
            auction.getAuctionName(),
            auction.getItemName(),
            auction.getStaratingPrice(),
            auction.getCurrentBid(),
            auction.getAuctionDate(),
            auction.getStatus()
        );
    }

	
}
