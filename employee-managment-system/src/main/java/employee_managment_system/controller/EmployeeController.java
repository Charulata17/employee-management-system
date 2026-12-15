
package employee_managment_system.controller;

import java.util.List;

import java.math.BigDecimal;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;

import employee_managment_system.dto.ApiResponse;
import employee_managment_system.dto.EmployeeRequestDTO;
import employee_managment_system.dto.EmployeeDTO;
import employee_managment_system.entity.Employee;
import employee_managment_system.service.EmployeeService;

@Tag(
	 name = "Employee Management",
	 description = "APIs for managing employee records"
)

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

   
    // Add employee using DTO
    @Operation(
    	summary = "Create a new employee",
    	description = "Adds a new employee record to the database"
    )
    @ApiResponses(value = {
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "201",
    				description = "Employee created successfully"
    		),
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "400",
    				description = "Invalid employee input or validation failure"
    		),
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "409",
    				description = "Employee email already exists"
    		)
    })
    @PostMapping("/dto")
    public ResponseEntity<ApiResponse<EmployeeDTO>> saveEmployeeDTO(
    		@Valid @RequestBody EmployeeRequestDTO requestDTO) {
    	
    	EmployeeDTO savedEmployee = employeeService.saveEmployeeDTO(requestDTO);
    	
    	ApiResponse<EmployeeDTO> response = new ApiResponse<>(
    			"Employee created Successfully",
    			savedEmployee
    	);
    	
    	return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    
    // Get all employees
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {

        List<Employee> employees = employeeService.getAllEmployees();

        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    // Get all employeesDTO
    @Operation(
    		summary = "Get all employees",
    		description = "Retrieves the list of all employees from the database"
    )
    @ApiResponses(value = {
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "200",
    				description = "Employees fetched successfully"
    		),
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "500",
    				description = "Internal server error"
    		)
    })
    @GetMapping("/dto")
    public ResponseEntity<ApiResponse<List<EmployeeDTO>>> getAllEmployeesDTO() {
    	
    	List<EmployeeDTO> employees = employeeService.getAllEmployeesDTO();
    	
    	ApiResponse<List<EmployeeDTO>> response = new ApiResponse<>(
    			"Employees fetched successfully",
    			employees
    	);
    	
    	return new ResponseEntity<>(response ,HttpStatus.OK);
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {

        Employee employees = employeeService.getEmployeeById(id);

        return new ResponseEntity<>(employees, HttpStatus.OK);
    }
    
    //Get All employee ID using DTO
    @Operation(
    		summary = "Get employee with pagination and sorting",
    		description = "Retrieves employee details using pagination and sorting"
    )
    @ApiResponses(value = {
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "200",
    				description = "Employee fetched successfully"
    		),
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "400",
    				description = "Invalid pagination or sorting parameters"
    		),
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "404",
    				description = "Employee not found"
    		)
    })
    @GetMapping("/dto/{id}")
    public ResponseEntity<ApiResponse<EmployeeDTO>> getEmployeeByIdDTO(
    		@PathVariable Long id) {
    	
    	EmployeeDTO employee = employeeService.getEmployeeByIdDTO(id);
    	
    	ApiResponse<EmployeeDTO> response = new ApiResponse<>(
    			"Employee fetched successfully",
    			employee
    	);
    	
    	return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @GetMapping("/dto/page")
    public ResponseEntity<ApiResponse<Page<EmployeeDTO>>> getEmployeeWithPaginationAndSorting(
    		@RequestParam(defaultValue = "0") int page,
    		@RequestParam(defaultValue = "5") int size,
    		@RequestParam(defaultValue = "id") String sortBy,
    		@RequestParam(defaultValue = "ASC") String sortDirection){
    	
    	Page<EmployeeDTO> employees = 
    			employeeService.getEmployeeWithPaginationAndSorting(
    					page, size, sortBy, sortDirection);
    	
    	ApiResponse<Page<EmployeeDTO>> response = new ApiResponse<>(
    			"Employees fetched successfully",
    			employees
    	);
    	
    	return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @GetMapping("/department/{department}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(
    		@PathVariable String department) {
    	
    	List<Employee> employees = 
    			employeeService.getEmployeesByDepartment(department);
    	
    	return new ResponseEntity<>(employees, HttpStatus.OK);
    }
    
    @GetMapping("/dto/department/{department}")
    public ResponseEntity<ApiResponse<List<EmployeeDTO>>> getEmployeesByDepartmentDTO(
    		@PathVariable String department) {
    	
    	List<EmployeeDTO> employees = 
    			employeeService.getEmployeesByDepartmentDTO(department);
    	
    	ApiResponse<List<EmployeeDTO>> response = new ApiResponse<>(
    			"Employees fetched by department successfully",
    			employees
    	);
    	
    	return new ResponseEntity<>(response,HttpStatus.OK);
    }
    
    @GetMapping("/dto/search")
    public ResponseEntity<ApiResponse<List<EmployeeDTO>>> searchEmployeesByName(
    		@RequestParam String name) {
    	
    	List<EmployeeDTO> employees = 
    			employeeService.searchEmployeesByName(name);
    	
    	ApiResponse<List<EmployeeDTO>> response = new ApiResponse<>(
    			"Employees searched successfully",
    			employees
    	);
    	
    	return new ResponseEntity<>(response,HttpStatus.OK);
    }
    
    @GetMapping("/dto/search/salary")
    public ResponseEntity<ApiResponse<List<EmployeeDTO>>> searchEmployeesBySalaryRange(
    		@RequestParam BigDecimal minSalary,
    		@RequestParam BigDecimal maxSalary) {
    	
    	List<EmployeeDTO> employees = 
    			employeeService.searchEmployeeBySalaryRange(minSalary, maxSalary);
    	
    	ApiResponse<List<EmployeeDTO>> response = new ApiResponse<>(
    			"Employees fetched by salary range successfully",
    			employees
    	);
    	
    	return new ResponseEntity<>(response,HttpStatus.OK);
    }
    
    // Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return new ResponseEntity<>(
                "Employee deleted successfully!",
                HttpStatus.OK
        );
    }
    
    //Delete Employee Using DTO
    @Operation(
    		summary = "Delete employee",
    		description = "Deletes an employee record using employee ID"
    )
    @ApiResponses(value = {
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "200",
    				description = "Employee deleted successfully"
    	    ),
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "404",
    				description = "Employee not found"
    		)
    })
    @DeleteMapping("/dto/{id}")
    public ResponseEntity<ApiResponse<String>> deleteEmployeeDTO(
    		@PathVariable Long id) {
    	
    	employeeService.deleteEmployeeDTO(id);
    	
    	ApiResponse<String> response = new ApiResponse<>(
    			"Employee deleted successfully",
    			"Employee ID: "+id
    	);
    	
    	return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    // Update Employee
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {

        Employee updatedEmployee =
        		employeeService.updateEmployee(id, employee);

        return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
    }
    
    //Update Employee Using DTO
    @Operation(
    		summary = "Update employee",
    		description = "Updates the details of an existing employee using employee ID"
    )
    @ApiResponses(value = {
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "200",
    				description = "Employee updated successfully"
    		),
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "400",
    				description = "Invalid employee details"
    		),
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "404",
    				description = "Employee not found"
    		),
    		@io.swagger.v3.oas.annotations.responses.ApiResponse(
    				responseCode = "409",
    				description = "Employee email already exists"
    		)
    })
    @PutMapping("/dto/{id}")
    public ResponseEntity<ApiResponse<EmployeeDTO>> updateEmployeeDTO(
    		@PathVariable Long id,
    		@Valid @RequestBody EmployeeRequestDTO requestDTO) {
    	
    	EmployeeDTO updatedEmployee = 
    			employeeService.updateEmployeeDTO(id, requestDTO);
    	
    	ApiResponse<EmployeeDTO> response = new ApiResponse<>(
    			"Employee updated successfully",
    			updatedEmployee
    	);
    	
    	return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
