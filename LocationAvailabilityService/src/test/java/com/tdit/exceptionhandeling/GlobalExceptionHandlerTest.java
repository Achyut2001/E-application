package com.tdit.exceptionhandeling;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void testHandleProductNotFoundException() {
        ProductNotFoundException ex = new ProductNotFoundException("Product not found");
        ResponseEntity<Map<String, Object>> response = handler.handleProductNotFoundException(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Product not found", response.getBody().get("message"));
    }

    @Test
    void testHandleProductNotSavedException() {
        ProductNotSavedException ex = new ProductNotSavedException("Product could not be saved");
        ResponseEntity<Map<String, Object>> response = handler.handleProductNotSavedException(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Product could not be saved", response.getBody().get("message"));
    }

    @Test
    void testHandleUserNotFoundException() {
        UserNotFoundException ex = new UserNotFoundException("User not found");
        ResponseEntity<Map<String, Object>> response = handler.handleUserNotFoundException(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("User not found", response.getBody().get("message"));
    }

    @Test
    void testHandleSellerNotFoundException() {
        SellerNotFoundException ex = new SellerNotFoundException("Seller not found");
        ResponseEntity<Map<String, Object>> response = handler.handleSellerNotFoundException(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Seller not found", response.getBody().get("message"));
    }

    @Test
    void testHandleRuntimeException() {
        RuntimeException ex = new RuntimeException("Runtime error occurred");
        ResponseEntity<Map<String, Object>> response = handler.handleRuntimeException(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Runtime error occurred", response.getBody().get("message"));
    }

    @Test
    void testHandleGlobalException() {
        Exception ex = new Exception("General error occurred");
        ResponseEntity<Map<String, Object>> response = handler.handleGlobalException(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("General error occurred", response.getBody().get("message"));
    }
}
