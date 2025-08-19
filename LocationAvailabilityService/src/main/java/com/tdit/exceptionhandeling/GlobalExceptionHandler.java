package com.tdit.exceptionhandeling;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import com.tdit.constant.ExceptionConstants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.tdit.constant.ExceptionConstants.ERROR_MESSAGE;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleProductNotFoundException(ProductNotFoundException ex) {
		Map<String, Object> errorResponse = new HashMap<>();
		errorResponse.put(ExceptionConstants.TIMESTAMP, LocalDateTime.now());
		errorResponse.put(ExceptionConstants.STATUS, HttpStatus.NOT_FOUND.value());
		errorResponse.put(ExceptionConstants.ERROR, ERROR_MESSAGE);
		errorResponse.put(ExceptionConstants.MESSAGE ,ex.getMessage());

		return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(ProductNotSavedException.class)
	public ResponseEntity<Map<String, Object>> handleProductNotSavedException(ProductNotSavedException ex) {
		Map<String, Object> errorResponse = new HashMap<>();
		errorResponse.put(ExceptionConstants.TIMESTAMP, LocalDateTime.now());
		errorResponse.put(ExceptionConstants.STATUS, HttpStatus.NOT_FOUND.value());
		errorResponse.put(ExceptionConstants.ERROR, ERROR_MESSAGE);
		errorResponse.put(ExceptionConstants.MESSAGE, ex.getMessage());

		return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleUserNotFoundException(UserNotFoundException ex) {
		Map<String, Object> errorResponse = new HashMap<>();
		errorResponse.put(ExceptionConstants.TIMESTAMP, LocalDateTime.now());
		errorResponse.put(ExceptionConstants.STATUS, HttpStatus.NOT_FOUND.value());
		errorResponse.put(ExceptionConstants.ERROR, ERROR_MESSAGE);
		errorResponse.put(ExceptionConstants.MESSAGE, ex.getMessage());

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	}

	@ExceptionHandler(SellerNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ResponseEntity<Map<String, Object>> handleSellerNotFoundException(SellerNotFoundException ex) {
		Map<String, Object> errorResponse = new HashMap<>();
		errorResponse.put(ExceptionConstants.TIMESTAMP, LocalDateTime.now());
		errorResponse.put(ExceptionConstants.STATUS, HttpStatus.NOT_FOUND.value());
		errorResponse.put(ExceptionConstants.ERROR, ERROR_MESSAGE);
		errorResponse.put(ExceptionConstants.MESSAGE, ex.getMessage());

		return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
	}

		@ExceptionHandler(RuntimeException.class)
		public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException ex) {
			Map<String, Object> errorResponse = new HashMap<>();
			errorResponse.put(ExceptionConstants.TIMESTAMP, LocalDateTime.now());
			errorResponse.put(ExceptionConstants.STATUS ,HttpStatus.INTERNAL_SERVER_ERROR.value());
			errorResponse.put(ExceptionConstants.ERROR, "Internal Server Error");
			errorResponse.put(ExceptionConstants.MESSAGE, ex.getMessage());

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}


	// Handle generic exceptions
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleGlobalException(Exception ex) {
		Map<String, Object> errorResponse = new HashMap<>();
		errorResponse.put(ExceptionConstants.TIMESTAMP, LocalDateTime.now());
		errorResponse.put(ExceptionConstants.STATUS, HttpStatus.INTERNAL_SERVER_ERROR.value());
		errorResponse.put(ExceptionConstants.ERROR, "Internal Server Error");
		errorResponse.put(ExceptionConstants.MESSAGE, ex.getMessage());

		return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
