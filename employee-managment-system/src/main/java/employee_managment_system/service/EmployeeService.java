
package employee_managment_system.service;

import java.util.List;

import java.math.BigDecimal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
 
import employee_managment_system.dto.EmployeeDTO;
import employee_managment_system.dto.EmployeeRequestDTO;
import employee_managment_system.entity.Employee;
import employee_managment_system.repository.EmployeeRepository;
import employee_managment_system.exception.ResourceNotFoundException;

@Service
public class EmployeeService {
	
	 private static final Logger logger = 
	    		LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Add new employee
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    //Get employees by department
    public List<Employee> getEmployeesByDepartment(String department) {
    	logger.info("Searching employees by department: {}", department);
    	
    	return employeeRepository.findByDepartment(department);
    }
    
    public List<EmployeeDTO> getEmployeesByDepartmentDTO(String department){
    	return employeeRepository.findByDepartment(department)
    			.stream()
    			.map(EmployeeDTO::fromEntity)
    			.toList();
    }
    
    public List<EmployeeDTO> searchEmployeesByName(String name){
    	
    	logger.info("Searching employees by name: {}", name);
    	
    	return employeeRepository.findByFirstNameContainingIgnoreCase(name)
    			.stream()
    			.map(EmployeeDTO::fromEntity)
    			.toList();
    }

    // Get employee by ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));
    }
    
    //Get Employee ID using DTO
    public EmployeeDTO getEmployeeByIdDTO(Long id) {
    	
    	logger.info("Fetching employee with ID: {}", id);
    	
    	Employee employee = getEmployeeById(id);
    	
    	return EmployeeDTO.fromEntity(employee);
    }

    // Delete employee
    public void deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        employeeRepository.delete(employee);
    }
    
    //Delete Employee using DTO
    public void deleteEmployeeDTO(Long id) {
    	
    	logger.info("Deleting employee with ID: {}", id);
    	
    	Employee employee = getEmployeeById(id);
    	employeeRepository.delete(employee);
    }
    
    //Update Employee 
    public Employee updateEmployee(Long id,Employee updatedEmployee) {
    	
    	Employee existingEmployee = getEmployeeById(id);
    	
    	existingEmployee.setFirstName(updatedEmployee.getFirstName());
    	existingEmployee.setLastName(updatedEmployee.getLastName());
    	existingEmployee.setEmail(updatedEmployee.getEmail());
    	existingEmployee.setDepartment(updatedEmployee.getDepartment());
    	existingEmployee.setSalary(updatedEmployee.getSalary());
    	
    	return employeeRepository.save(existingEmployee);
    }
    
    
    
    // Update employee using DTO
    public EmployeeDTO updateEmployeeDTO(Long id, EmployeeRequestDTO requestDTO) {
    	
    	logger.info("Updating employee with ID: {}", id);
    	
    	Employee existingEmployee = getEmployeeById(id);
    	
    	existingEmployee.setFirstName(requestDTO.getFirstName());
    	existingEmployee.setLastName(requestDTO.getLastName());
    	existingEmployee.setEmail(requestDTO.getEmail());
    	existingEmployee.setDepartment(requestDTO.getDepartment());
    	existingEmployee.setSalary(requestDTO.getSalary());
    	
    	Employee updateEmployee = employeeRepository.save(existingEmployee);
    	
    	return EmployeeDTO.fromEntity(updateEmployee);
    }
    
    //Find Employee
    public List<EmployeeDTO> getAllEmployeesDTO() {
    	
    	logger.info("Fetching all employees");

        List<Employee> employees = employeeRepository.findAll();

        return employees.stream()
                .map(EmployeeDTO::fromEntity)
                .toList();
    }
    
    public List<EmployeeDTO> searchEmployeeBySalaryRange(    		
    		BigDecimal minSalary, BigDecimal maxSalary) {
    	
    	if(minSalary == null | maxSalary == null) {
    		throw new IllegalArgumentException(
    				"Minimum and Maximum salary are required");
    	}
    	
    	logger.info("Searching employees by salary range: {} to {}", minSalary, maxSalary);
		
		if (minSalary.compareTo(maxSalary) > 0) {
			throw new IllegalArgumentException(
			       "Minimum salary cannot be greater than maximum salary");
		}

    	return employeeRepository.findBySalaryBetween(minSalary, maxSalary)
    			.stream()
    			.map(EmployeeDTO::fromEntity)
    			.toList();
    }
    
    //Saved Employee
    public EmployeeDTO saveEmployeeDTO(EmployeeRequestDTO requestDTO) {
    	
    	logger.info("Creating a new employee");
    	
        logger.debug("Saving employee details to database");
    			
    	logger.info("Saving a new employee record:");
    	
    	Employee employee = requestDTO.toEntity();
    	
    	Employee savedEmployee = employeeRepository.save(employee);
    		
    	return EmployeeDTO.fromEntity(savedEmployee);
    	
    }
    
    public Page<EmployeeDTO> getEmployeeWithPaginationAndSorting(
    		int page,
    		int size,
    		String sortBy,
    		String sortDirection) {
    	if(page < 0) {
			throw new IllegalArgumentException("Page number cannot be negative");
		}
		
		if(size <= 0) {
			throw new IllegalArgumentException("Page size must be greater than zero");
		}
		
		if(sortBy == null || sortBy.isBlank()) {
			throw new IllegalArgumentException(
					"Sort field cannot be empty");
		}
		
		if(sortDirection == null || sortDirection.isBlank()) {
			throw new IllegalArgumentException(
					"Sort direction cannot be empty");
		}
		
		List<String> allowedSortFields = List.of(
				"id","firstName","lastName","email","department","salary"
		);
		
		if(!allowedSortFields.contains(sortBy)) {
			throw new IllegalArgumentException(
					"Invalid sort field:" + sortBy);
		}
    	
    	Sort.Direction direction = 
    		    Sort.Direction.fromString(sortDirection);
    	
    	Pageable pageable = PageRequest.of(
    			page,
    			size,
    			Sort.by(direction, sortBy)
    	);
    	
    	return employeeRepository.findAll(pageable)
    			.map(EmployeeDTO::fromEntity);
    }
    
  
}








