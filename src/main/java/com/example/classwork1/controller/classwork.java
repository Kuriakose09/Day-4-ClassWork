package com.example.classwork1.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.classwork1.Models.Product;
import java.util.*;


@Controller
public class classwork {
	@GetMapping("/product")
	public String product(Model model) {
		Product product = new Product(101,"Sugar",(float)55.5);
		model.addAttribute("product", product);
		return "product";
	}

	@GetMapping("/products")
	public String products(Model model) {
		List<Product> products = new ArrayList<>();
		products.add(new Product(101,"Sugar",(float)55.5));
		products.add(new Product(102,"Salt",(float)20.0));
		products.add(new Product(102,"Wheat Flour",(float)38.75));
		model.addAttribute("products", products);
		return "products";
	}
}
