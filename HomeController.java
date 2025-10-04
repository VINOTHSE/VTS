package com.vts.product.service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.vts.product.service.entity.Product;
import com.vts.product.service.repository.ProductRepository;

@Controller
public class HomeController {
	
	@Autowired
	private ProductRepository productRep;
	
	@GetMapping("/")
	public String home() {
		return "home"; // resolves to templates/home.html
	}

	@GetMapping("/products")
	public String getProduct(Model model) {

		List<Product> products= productRep.findAll();
        model.addAttribute("products", products);
		return "product";

	}
}
