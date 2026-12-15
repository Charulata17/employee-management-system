package employee_managment_system.dto;

import java.math.BigDecimal;

import employee_managment_system.entity.Employee;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
	"id",
	"firstName",
	"lastName",
	"department",
	"salary"
})

public class EmployeeDTO {

	private Long id;
    private String firstName;
    private String lastName;
    private String department;
    private BigDecimal salary;
    

    public EmployeeDTO() {
        
    }

    public EmployeeDTO(String firstName, String lastName,
                       String department, BigDecimal salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.salary = salary;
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
    
    public Long getId() {
    	return id;
    }
    
    public void setId(Long id) {
    	this.id = id;
    }
    
    public static EmployeeDTO fromEntity(Employee employee) {
    	
    	EmployeeDTO dto = new EmployeeDTO(
    			employee.getFirstName(),
    			employee.getLastName(),
    			employee.getDepartment(),
    			employee.getSalary()
    	);
    	
    	dto.setId(employee.getId());
    	
    	return dto;
    }
    
    public Employee toEntity() {

        Employee employee = new Employee();

        employee.setId(this.id);
        employee.setFirstName(this.firstName);
        employee.setLastName(this.lastName);
        employee.setDepartment(this.department);
        employee.setSalary(this.salary);
        

        return employee;
    }
}
