
package employee_managment_system.exception;

import java.util.HashMap;

import java.util.Map;

import employee_managment_system.dto.ApiResponse;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.converter.HttpMessageNotReadableException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiResponse<String>> handleInvalidJson(
			HttpMessageNotReadableException exception){
		ApiResponse<String> response = new ApiResponse<>(
				"Invalid JSON request.Please check your request body.",
				null
		);
		
		return new ResponseEntity<>(
				response,
				HttpStatus.BAD_REQUEST
		);
	}

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleResourceNotFound(
            ResourceNotFoundException exception) {

        ApiResponse<String> response = new ApiResponse<>(
        		exception.getMessage(),
        		null
        );
       return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        Map<String, String> errors = new HashMap<>();

        exception.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });
        
        ApiResponse<Map<String,String>> response = new ApiResponse<>(
        		"Validation failed",
        		errors
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<String>> handleDuplicateEmail(
    		DataIntegrityViolationException exception) {
    	
    	ApiResponse<String> response = new ApiResponse<>(
    			"Email already exists.Please use another email.",
    			null
    	);
    	
    	return new ResponseEntity<>(response,HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<String>> handleIllegalArgumentException(
    		IllegalArgumentException ex){
    	
    	ApiResponse<String> response = new ApiResponse<>(
    			ex.getMessage(),
    			null
    	);
    	
    	return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handleGeneralexception(
    		Exception exception){
    	
    	ApiResponse<String> response = new ApiResponse<>(
    			"An unexpected error occurred",
    			null
    	);
    	
    	return new ResponseEntity<>(
    			response,
    			HttpStatus.INTERNAL_SERVER_ERROR 
    	);
    }
}

















