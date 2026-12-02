package com.exam3;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Employee {

	private int eid;
	private String ename;
	private String desg;
	private Manager manager;
	private List<Project> projects;
}
