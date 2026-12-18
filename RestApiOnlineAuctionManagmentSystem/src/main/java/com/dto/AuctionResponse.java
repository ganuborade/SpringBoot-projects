package com.dto;

import java.util.Date;

import jakarta.validation.constraints.NotNull;

public record AuctionResponse(@NotNull int auctionId,String auctionName,String itemName,double staratingPrice,double currentBid,Date auctionDate,String status) {

	
}
