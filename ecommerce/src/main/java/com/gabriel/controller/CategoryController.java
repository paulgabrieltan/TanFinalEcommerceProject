package com.gabriel.controller;

import com.gabriel.model.Product;
import com.gabriel.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@Slf4j
public class CategoryController {

	@Autowired
	private ProductService productService;

	@GetMapping("/api/category")
	public ResponseEntity<?> getCategories() {
		HttpHeaders headers = new HttpHeaders();
		try {
			List<Product> products = productService.getAllProducts();
			Set<String> categories = products.stream()
					.map(Product::getCategoryName)
					.filter(n -> n != null && !n.isEmpty())
					.collect(Collectors.toSet());
			return ResponseEntity.ok(categories);
		} catch (Exception ex) {
			log.error("Failed to retrieve categories: {}", ex.getMessage(), ex);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
	}
}
