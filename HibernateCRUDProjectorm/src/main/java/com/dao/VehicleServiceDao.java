package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.connection.HibernateUtil;
import com.entity.VehicleService;

public class VehicleServiceDao {

	public String insertData(List<VehicleService> data) {
		Session session = HibernateUtil.getSession().openSession();
		Transaction transaction = session.beginTransaction();

		for (VehicleService value : data) {
			session.persist(value);
		}

		transaction.commit();
		session.close();
		return "Data Inserted";
	}
}
