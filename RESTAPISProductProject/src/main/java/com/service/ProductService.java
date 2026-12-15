package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.ProductDto;
import com.entity.Product;
import com.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository repository;

	public List<Product> getAllProduct() {

		return repository.findAll();
	}

	public Product getAProduct(int id) {

		Product product = repository.findById(id).orElseThrow(() -> new RuntimeException("Product Not found!"));

		return product;
	}

	public String insertProduct(Product product) {
		if (product != null) {
			repository.save(product);
			return "Product added";
		} else {
			return "No Product found!";
		}

	}

	public String updateProduct(int id, ProductDto product) {
		Product aProduct = repository.findById(id).get();
		if (aProduct != null) {

			aProduct.setProd_name(product.getProd_name());
			aProduct.setProd_description(product.getProd_description());
			;
			aProduct.setProd_price(product.getProd_price());
			aProduct.setInStock(product.isInStock());

			repository.save(aProduct);
			return "Product updated";
		} else {
			return "Not product found!";
		}

	}

	public String updateProductInChunks(int id, ProductDto product) {
		Product aProduct = repository.findById(id).get();
		System.out.println(aProduct);
		boolean result = false;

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
			return "Product updated";
		} else {
			return "Product Values not found";
		}
	}

	public String deleteProduct(int id) {
		Product aProduct = repository.findById(id).get();
		repository.delete(aProduct);
		return "Data Deleted";
	}

}
