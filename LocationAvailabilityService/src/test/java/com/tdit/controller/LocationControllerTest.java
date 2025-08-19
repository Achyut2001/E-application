package com.tdit.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.tdit.ClientApp.ClientApp;
import com.tdit.service.LocationAvailabilityService;

@ExtendWith(MockitoExtension.class)
class LocationControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ClientApp clientApp;

    @Mock
    private LocationAvailabilityService locationAvailability;

    @InjectMocks
    private LocationController locationController;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(locationController).build();
    }


    @Test
    void testCheckProductAvailability_Success() throws Exception {
        int userId = 1;
        int productId = 101;
        String mockResponse = "Service Available";

        when(clientApp.processRequest(userId, productId)).thenReturn(mockResponse);

        mockMvc.perform(get("/Serviceability/isServiceAvailable/{uid}/{pid}", userId, productId))
                .andExpect(status().isOk())
                .andExpect(content().string(mockResponse));

        verify(clientApp, times(1)).processRequest(userId, productId);
    }


    @Test
    void testCheckServiceAvailabilityByPin_Success() throws Exception {
        int pin = 560001;
        String mockResponse = "Service Available for pin 560001";

        when(clientApp.processRequest(String.valueOf(pin))).thenReturn(mockResponse);

        mockMvc.perform(get("/Serviceability/isServiceAvailable")
                        .param("pin", String.valueOf(pin)))
                .andExpect(status().isOk())
                .andExpect(content().string(mockResponse));

        verify(clientApp, times(1)).processRequest(String.valueOf(pin));
    }


    @Test
    void testCheckServiceAvailabilityByPin_Exception() throws Exception {
        int pin = 560001;

        when(clientApp.processRequest(String.valueOf(pin))).thenThrow(new RuntimeException("Internal Error"));

        mockMvc.perform(get("/Serviceability/isServiceAvailable")
                        .param("pin", String.valueOf(pin)))
                .andExpect(status().isInternalServerError());

        verify(clientApp, times(1)).processRequest(String.valueOf(pin));
    }
}
