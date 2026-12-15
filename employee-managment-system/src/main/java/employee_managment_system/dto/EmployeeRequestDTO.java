package employee_managment_system.dto;

import java.math.BigDecimal;


import employee_managment_system.entity.Employee;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotNull;

public class EmployeeRequestDTO {

	@NotBlank(message ="First name is required")
    private String firstName;
	
	@NotBlank(message ="Last name is required")
    private String lastName;
	
	@jakarta.validation.constraints.Size(
		max = 100,
		message = "Email cannot exceed 100 characters"
	)
	@NotBlank(message ="Email is required")
	@Email(message ="Please enter a valid email Address")
	@Size(max = 100, message = "Email cannot exceed 100 characters")
    private String email;
	
	@NotBlank(message ="Department is required")
    private String department;
	
	@NotNull(message ="Salary is required")
	@Positive(message ="Salary must be greater than zero")
    private BigDecimal salary;
	
	public EmployeeRequestDTO() {
		
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public BigDecimal getSalary() {
		return salary;
	}

	public void setSalary(BigDecimal salary) {
		this.salary = salary;
	}
	
	
	public Employee toEntity() {
		
		Employee employee = new Employee();
		
		employee.setFirstName(this.firstName);
		employee.setLastName(this.lastName);
		employee.setEmail(this.email);
		employee.setDepartment(this.department);
		employee.setSalary(this.salary);
		
		return employee;
	}

}



















