package com.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dto.AuctionRequest;
import com.dto.AuctionResponse;
import com.repository.AuctionRepository;
import com.service.AuctionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/app")
public class AuctionController {

	private final AuctionRepository auctionRepository;
	private AuctionService service;

	public AuctionController(AuctionService service, AuctionRepository auctionRepository) {

		this.service = service;
		this.auctionRepository = auctionRepository;
	}
	
	@PostMapping("/auction")
	public ResponseEntity<String> save(@Valid @RequestBody AuctionRequest request)
	{
		if(request==null ||request.auctionName()==null||request.auctionName().trim().isEmpty())
		{
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Auction record not added");
		}
		
		 AuctionResponse response = service.insert(request);
		 return ResponseEntity.status(HttpStatus.CREATED).body("Auction record inserted");
	}
	
	@GetMapping("/data/{id}")
	public ResponseEntity<?> getById(@Valid @PathVariable("id") int id)
	{
		AuctionResponse auctionResponse = service.get(id);
		if(auctionRepository!=null)
		{
			return ResponseEntity.ok(auctionResponse);
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Data not found");
	}
	
	
	@GetMapping("/")
    public ResponseEntity<Page<AuctionResponse>> getAllAuctions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "auctionId") String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        Page<AuctionResponse> auctions = service.findAll(pageable);

        return ResponseEntity.ok(auctions);
    }
}
