package com.tdit.controller;

import com.tdit.exceptionhandeling.GlobalExceptionHandler;
import com.tdit.exceptionhandeling.SellerNotFoundException;
import com.tdit.SellerRepository.SellerRepo;
import com.tdit.model.Seller;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class SellerControllerTest {

    @Mock
    private SellerRepo sellerRepo;

    @InjectMocks
    private SellerController sellerController;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(sellerController)
                .setControllerAdvice(new GlobalExceptionHandler()) // Ensure exception handling is tested
                .build();
    }


    @Test
    public void testAddSeller_Success() throws Exception {
        Seller seller = new Seller(1, "Satish mishra", "No1 seller in market");
        when(sellerRepo.save(any(Seller.class))).thenReturn(seller);

        mockMvc = MockMvcBuilders.standaloneSetup(sellerController).build();

        mockMvc.perform(MockMvcRequestBuilders.post("/seller/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"name\":\"Satish mishra\",\"description\":\"No1 seller in market\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Satish mishra"));
    }

    @Test
    public void testGetSellerById_Success() throws Exception {
        Seller seller = new Seller(1, "Satish mishra", "No1 seller in marketSatish mishra");
        when(sellerRepo.findById(1)).thenReturn(Optional.of(seller));

        mockMvc = MockMvcBuilders.standaloneSetup(sellerController).build();

        mockMvc.perform(MockMvcRequestBuilders.get("/seller/1"))
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.name").value("Satish mishra"));
    }


    @Test
    public void testGetSellerById_NotFound() throws Exception {
        int sellerId = 5;
        when(sellerRepo.findById(sellerId))
                .thenThrow(new SellerNotFoundException("Seller is not available for given ID"));

        mockMvc.perform(MockMvcRequestBuilders.get("/seller/" + sellerId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Resource Not Found"))
                .andExpect(jsonPath("$.message").value("Seller is not available for given ID"))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    public void testGetAllSellers_Success() throws Exception {
        Seller seller1 = new Seller(1, "Satish mishra", "Satish mishra");
        Seller seller2 = new Seller(2, "Satish mishra", "Satish mishra");
        when(sellerRepo.findAll()).thenReturn(Arrays.asList(seller1, seller2));

        mockMvc = MockMvcBuilders.standaloneSetup(sellerController).build();

        mockMvc.perform(MockMvcRequestBuilders.get("/seller/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}
