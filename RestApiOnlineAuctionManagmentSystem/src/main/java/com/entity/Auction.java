package com.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Auction_data")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Auction {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "auction_id", length = 4)
	private int auctionId;

	@Column(name = "auction_name", length = 20) // Fixed duplicate column name
	private String auctionName;

	@Column(name = "item_name", length = 20)
	private String itemName;

	@Column(name = "starating_price")
	private double staratingPrice;

	@Column(name = "current_bid")
	private double currentBid;

	@Column(name = "auction_date")
	private Date auctionDate;

	@Column(name = "status", length = 5)
	private String status;
}
