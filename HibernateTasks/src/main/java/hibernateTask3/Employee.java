package hibernateTask3;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;

@Entity
@Table(name="employee_data")
@Data
public class Employee {

	@Id
	@Column(name = "emp_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	
	@Column(name = "emp_name")
	private String name;
	
	
	@Column(name = "emp_address",length = 30)
	private String fullAddress;
	
	@Column(name = "company_name")
	private String companyName;
	
	@Transient
	private String hrMail;
	
	@Column(name = "emp_join_date")
	private LocalDate joinDate;
	
	@Column(name = "emp_join_time")
	private LocalTime joinTime;
	
	@Column(name = "project_assign_date")
	private LocalDateTime projectAssignDate;
	
	@Lob
	@Column(name = "emp_img")
	private byte[] profilePhoto;
}
