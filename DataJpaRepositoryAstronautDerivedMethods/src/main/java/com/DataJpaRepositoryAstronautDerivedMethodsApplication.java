package com;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.entity.Astronaut;
import com.repository.AstronautRepository;
import com.service.AstronautService;

@SpringBootApplication
public class DataJpaRepositoryAstronautDerivedMethodsApplication {

	private final AstronautRepository astronautRepository;

	DataJpaRepositoryAstronautDerivedMethodsApplication(AstronautRepository astronautRepository) {
		this.astronautRepository = astronautRepository;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		ApplicationContext contex = SpringApplication.run(DataJpaRepositoryAstronautDerivedMethodsApplication.class,
				args);

		AstronautService bean = contex.getBean(AstronautService.class);
		while (true) {
			System.out.println();
			System.out.println("1.Add data");
			System.out.println("2.Retrive all data");
			System.out.println("3.Ritrive by id");
			System.out.println("4.Exit");
			System.out.println("5.Ritrive by name");
			System.out.println("6.Ritrive by Mission count > ?");
			System.out.println();
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1 -> {
				System.out.println("Enter astro name: ");
				String name = sc.next();
				System.out.println("Enter astro age: ");
				int age = sc.nextInt();
				System.out.println("Enter astro nationality :");
				sc.nextLine();
				String nationality = sc.nextLine();
				System.out.println("Enter astro spaceAgency :");
				String spaceAgency = sc.nextLine();
				System.out.println("Enter astro experienceYears :");
				int experienceYears = sc.nextInt();
				System.out.println("Enter astro missionCount :");
				int missionCount = sc.nextInt();

				Astronaut as = new Astronaut(name, age, nationality, spaceAgency, experienceYears, missionCount);
				Astronaut data = bean.saveData(as);
				if (data != null) {

					System.out.println("Astronaut added into database with id: " + data.getAstronautid());
				}
				else
				{
					System.out.println("Something went wrong try again..");
				}
			}
			case 2 -> {

				List<Astronaut> at = bean.getAll();
				if (!at.isEmpty()) {
					at.forEach(System.out::println);
				} else {
					System.out.println("Table Astronaut is empty first add data in table");
				}
			}
			case 3 -> {

				System.out.println("Enter astro id to find :");
				long id = sc.nextLong();
				Astronaut a = bean.getByid(id);
				if (a != null) {
					System.out.println(a);
				} else {
					System.out.println("Data not found with this id: " + id + " try agin");
				}

			}
			case 4 -> {
				System.out.println("Thank you..!");
				System.exit(0);

			}
			case 5 -> {

				System.out.println("Enter astro name to find :");
				sc.nextLine();
				String name = sc.nextLine();
				List<Astronaut> a = bean.getByName(name);
				if (!a.isEmpty()) {
					a.forEach(System.out::println);
				} else {
					System.out.println("Data not found with this id: " + name + " try agin");
				}

			}
			case 6 -> {

				System.out.println("Enter mission count :");
				int count = sc.nextInt();
				List<Astronaut> a = bean.geByMissionCount(count);
				if (!a.isEmpty()) {
					a.forEach(System.out::println);
				} else {
					System.out.println("Data not found with this id: " + count + " try agin");
				}

			}
			default -> {
				System.out.println("Invalid input");
			}
			}
		}

	}

}
