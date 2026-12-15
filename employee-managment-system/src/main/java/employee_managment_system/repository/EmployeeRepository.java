package employee_managment_system.repository;

import java.util.List;
import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;

import employee_managment_system.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
	List<Employee> findByDepartment(String department);
	
	List<Employee> findByFirstNameContainingIgnoreCase(String firstName);
	
	List<Employee> findBySalaryBetween(BigDecimal minSalary,BigDecimal maxSalary);

}
