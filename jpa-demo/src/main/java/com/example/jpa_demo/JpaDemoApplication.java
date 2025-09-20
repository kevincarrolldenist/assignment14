package com.example.jpa_demo;

import com.example.jpa_demo.entity.Product;
import com.example.jpa_demo.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class JpaDemoApplication {

	@Autowired
	private ProductRepository productRepository;

	public static void main(String[] args) {
		SpringApplication.run(JpaDemoApplication.class, args);
	}

	@PostConstruct
	public void runDemo() {
		productRepository.deleteAll();

		productRepository.save(new Product("Laptop Pro", 1200.0, "Electronics", 50, LocalDate.now().minusWeeks(2), null));
		productRepository.save(new Product("Mouse Wireless", 25.0, "Electronics", 150, LocalDate.now().minusDays(5), null));
		productRepository.save(new Product("Keyboard Mechanical", 75.0, "Electronics", 0, LocalDate.now().minusMonths(1), null));
		productRepository.save(new Product("Coffee Maker", 80.0, "Home Appliances", 30, LocalDate.now().minusWeeks(3), null));
		productRepository.save(new Product("Blender Max", 150.0, "Home Appliances", 10, LocalDate.now().minusDays(10), null));
		productRepository.save(new Product("Organic Apples", 3.5, "Groceries", 200, LocalDate.now().minusDays(1), LocalDate.now().plusDays(7)));
		productRepository.save(new Product("Milk 1L", 2.0, "Groceries", 5, LocalDate.now().minusDays(2), LocalDate.now().plusDays(3)));
		productRepository.save(new Product("Smartphone X", 800.0, "Electronics", 20, LocalDate.now().minusMonths(3), null));
		productRepository.save(new Product("Tablet Lite", 300.0, "Electronics", 12, LocalDate.now().minusMonths(2), null));
		productRepository.save(new Product("Desk Chair", 180.0, "Furniture", 8, LocalDate.now().minusWeeks(4), null));

		System.out.println("--- Find products between $50 and $100 ---");
		List<Product> productsInRange = productRepository.findByPriceBetween(50.0, 100.0);
		productsInRange.forEach(System.out::println);

		System.out.println("\n--- Find products by name containing 'lap' (case-insensitive) ---");
		List<Product> productsByName = productRepository.findByNameContainingIgnoreCase("lap");
		productsByName.forEach(System.out::println);

		System.out.println("\n--- Find products in 'Electronics' or 'Groceries' categories ---");
		List<Product> productsInCategories = productRepository.findByCategoryIn(Arrays.asList("Electronics", "Groceries"));
		productsInCategories.forEach(System.out::println);

		System.out.println("\n--- Top 3 cheapest products in 'Electronics' ---");
		List<Product> top3Electronics = productRepository.findTop3ByCategoryOrderByPriceAsc("Electronics");
		top3Electronics.forEach(System.out::println);

		System.out.println("\n--- Products created after last week ---");
		List<Product> newProducts = productRepository.findByCreatedDateAfter(LocalDate.now().minusWeeks(1));
		newProducts.forEach(System.out::println);

		System.out.println("\n--- Average price per category ---");
		List<Object[]> avgPrices = productRepository.findAveragePriceByCategory();
		avgPrices.forEach(arr -> System.out.println("Category: " + arr[0] + ", Avg Price: " + arr[1]));

		System.out.println("\n--- Most popular category (by product count) ---");
		List<Object[]> mostPopular = productRepository.findMostPopularCategory();
		mostPopular.forEach(arr -> System.out.println("Category: " + arr[0] + ", Count: " + arr[1]));

		System.out.println("\n--- Total stock value per category ---");
		List<Object[]> stockValues = productRepository.calculateStockValueByCategory();
		stockValues.forEach(arr -> System.out.println("Category: " + arr[0] + ", Total Stock Value: " + arr[1]));

		System.out.println("\n--- Out-of-stock products ---");
		List<Product> outOfStock = productRepository.findByStockEquals(0);
		outOfStock.forEach(System.out::println);

		System.out.println("\n--- Low-stock products (stock < 10) ---");
		List<Product> lowStock = productRepository.findByStockLessThan(10);
		lowStock.forEach(System.out::println);

		System.out.println("\n--- Products expiring before " + LocalDate.now().plusDays(5) + " ---");
		List<Product> expiringSoon = productRepository.findByExpiryDateBefore(LocalDate.now().plusDays(5));
		expiringSoon.forEach(System.out::println);

		System.out.println("\n--- Increasing price by 10% for 'Home Appliances' ---");
		int updatedCount = productRepository.increasePriceByCategory("Home Appliances");
		System.out.println("Updated " + updatedCount + " products.");
		productRepository.findByCategoryIn(Arrays.asList("Home Appliances")).forEach(System.out::println);

		System.out.println("\n--- Deleting out-of-stock products ---");
		int deletedCount = productRepository.deleteOutOfStockProducts();
		System.out.println("Deleted " + deletedCount + " products.");
		productRepository.findAll().forEach(System.out::println);

		System.out.println("\n--- Most expensive product in each category ---");
		List<Product> mostExpensivePerCategory = productRepository.findMostExpensiveProductInEachCategory();
		mostExpensivePerCategory.forEach(System.out::println);
	}
}
