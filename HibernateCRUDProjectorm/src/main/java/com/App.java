package com;

import java.util.LinkedList;
import java.util.List;

import com.dao.VehicleServiceDao;
import com.entity.VehicleService;

public class App 
{
    public static void main( String[] args )
    {
    	
    	VehicleServiceDao p=new VehicleServiceDao();
    	VehicleService service=new VehicleService();
    	
    	service.setOwnerName("sam");
    	service.setVehicleNumber("MH 44 X 5571");
    	service.setServiceCost(500.0);
    	service.setServiceDate("12-11-2026");
    	service.setServiceStatus("Done");
    	service.setServicetype("paid");
    	service.setVehicleModel("BS6");
    	
    	List<VehicleService> list=new LinkedList<VehicleService>();
    	list.add(service);
    	
    	System.out.println(p.insertData(list));
    	
    	
    }
}
