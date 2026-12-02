package day10Task;

import java.util.List;

public class College {

	private List<Student> students;

	public List<Student> getStudents() {
		return students;
	}
	
	public void setStudents(List<Student> students) {
		this.students = students;
	}

	public void display()
	{
		System.out.println("--- College Student Records ---");
        for (Student student : students) {
            System.out.println(student);
        }
	}
}
