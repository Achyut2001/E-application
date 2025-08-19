package com.tdit.Service;


import com.tdit.SellerRepository.ProductRepo;
import com.tdit.SellerRepository.SellerRepo;
import com.tdit.model.Product;
import com.tdit.model.ProductRequestDTO;
import com.tdit.model.Seller;
import com.tdit.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepo productRepository;

    @Mock
    private SellerRepo sellerRepository;

    @InjectMocks
    private ProductService productService;

    private ProductRequestDTO productRequest;
    private Seller seller;
    private Product product;

    @BeforeEach
    void setUp() {
        productRequest = new ProductRequestDTO();
        productRequest.setSellerId(1);
        productRequest.setName("Test Product");
        productRequest.setDescription("Test Description");

        seller = new Seller();
        seller.setSellerId(1);
        seller.setName("Test Seller");

        product = new Product();
        product.setName("Test Product");
        product.setDescription("Test Description");
        product.setSeller(seller);
    }

    @Test
    void addProduct_ShouldSaveProduct_WhenSellerExists() {
        when(sellerRepository.findById(1)).thenReturn(Optional.of(seller));
        when(productRepository.save(any(Product.class))).thenReturn(product);

        Product savedProduct = productService.addProduct(productRequest);

        assertNotNull(savedProduct);
        assertEquals("Test Product", savedProduct.getName());
        assertEquals("Test Description", savedProduct.getDescription());
        assertEquals(seller, savedProduct.getSeller());

        verify(sellerRepository, times(1)).findById(1);
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    void addProduct_ShouldThrowException_WhenSellerNotFound() {
        when(sellerRepository.findById(1)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                productService.addProduct(productRequest));

        assertEquals("Seller not found", exception.getMessage());

        verify(sellerRepository, times(1)).findById(1);
        verify(productRepository, never()).save(any(Product.class));
    }
}
