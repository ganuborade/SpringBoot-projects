package com.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.dto.ProductDto;
import com.entity.Product;
import com.repository.ProductRepository;

@Service
public class ProductService {

	private ProductRepository repository;

	public ProductService(ProductRepository repository) {

		this.repository = repository;
	}

	public ResponseEntity<List<Product>> getAllProduct() {

		List<Product> all = repository.findAll();
		if (all.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		return ResponseEntity.ok(all);
	}

	public ResponseEntity<Product> getAProduct(int id) {

		Product product = repository.findById(id).orElse(null);

		if (product == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		return ResponseEntity.ok(product);
	}

	public ResponseEntity<String> insertProduct(Product product) {
		if (product == null) {
			repository.save(product);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
		} else {
			return ResponseEntity.ok("Product added");
		}

	}

	public ResponseEntity<String> updateProduct(int id, ProductDto product) {
		Product aProduct = repository.findById(id).orElse(null);
		if (aProduct != null) {

			aProduct.setProd_name(product.getProd_name());
			aProduct.setProd_description(product.getProd_description());
			;
			aProduct.setProd_price(product.getProd_price());
			aProduct.setInStock(product.isInStock());

			repository.save(aProduct);
			return ResponseEntity.ok("Product updated");
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
		}

	}

	public ResponseEntity<String> updateProductInChunks(int id, ProductDto product) {
		Product aProduct = repository.findById(id).orElse(null);
		boolean result = false;

		if (aProduct != null) {
			if (product.getProd_description() != null) {
				aProduct.setProd_description(product.getProd_description());
				result = true;

			}
			if (product.getProd_price() != 0.0) {
				aProduct.setProd_price(product.getProd_price());
				result = true;
			}
			if (product.isInStock() != false) {
				aProduct.setInStock(product.isInStock());
				result = true;
			}

			if (result) {

				repository.save(aProduct);
				return ResponseEntity.ok("Product updated");
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
			}
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
		}
	}

	public ResponseEntity<String> deleteProduct(int id) {
		Product aProduct = repository.findById(id).orElse(null);
		if (aProduct == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
		}
		repository.deleteById(id);
		return ResponseEntity.ok("Data Deleted");
	}

}
