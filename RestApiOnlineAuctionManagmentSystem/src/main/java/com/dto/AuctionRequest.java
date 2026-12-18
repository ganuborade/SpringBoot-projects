package com.dto;

import java.util.Date;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AuctionRequest(@NotBlank String auctionName,@NotBlank String itemName,@Min(value = 1000) double staratingPrice,@Min(value=100) double currentBid,Date auctionDate,@NotNull String status) {

}
