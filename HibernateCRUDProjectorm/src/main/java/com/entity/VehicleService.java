package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="vehicle_data")
@Data
public class VehicleService {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name="service_id",length = 10)
	private int serviceId;
	
	@Column(name="vehicle_number",length = 20)
	private String vehicleNumber;
	
	@Column(name="owner_name",length = 20)
	private String ownerName;
	
	@Column(name = "vehicle_model",length = 10)
	private String vehicleModel;
	
	@Column(name="service_type",length=20)
	private String servicetype;
	
	@Column(name="service_cost",length = 10)
	private double serviceCost;
	
	@Column(name="serive_date",length = 10)
	private String serviceDate;
	
	@Column(name="service_status",length = 10)
	private String serviceStatus; 
	
}
