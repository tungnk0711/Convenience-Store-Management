package com.store.ui;

import com.store.model.Electronics;
import com.store.model.FreshFood;
import com.store.model.Product;
import com.store.service.IOrderService;
import com.store.service.IProductService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Console presentation layer to route user input to service layer.
 */
public class MenuConsole {
    private final IProductService productService;
    private final IOrderService orderService;
    private final Scanner scanner;

    public MenuConsole(IProductService productService, IOrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readIntInput();
            switch (choice) {
                case 1:
                    // TODO: Students implement this
                    handleCreateProduct();
                    break;
                case 2:
                    // TODO: Students implement this
                    handleListProducts();
                    break;
                case 3:
                    // TODO: Students implement this
                    handleCreateOrder();
                    break;
                case 4:
                    // TODO: Students implement this
                    handleCheckoutOrder();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n===== Convenience Store Management System =====");
        System.out.println("1. Create product");
        System.out.println("2. List products");
        System.out.println("3. Create order");
        System.out.println("4. Checkout order");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private int readIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    private void handleCreateProduct() {
        try {
            Product product = readProductFromInput();
            productService.createProduct(product);
            System.out.println("Product created successfully: " + product.getId());
        } catch (Exception ex) {
            System.out.println("Create product failed: " + ex.getMessage());
        }
    }

    private void handleListProducts() {
        // TODO: Students implement this
        productService.getAllProducts();
    }

    private void handleCreateOrder() {
        // TODO: Students implement this
    }

    private void handleCheckoutOrder() {
        // TODO: Students implement this
    }

    private Product readProductFromInput() {
        System.out.println("Select product type:");
        System.out.println("1. FreshFood");
        System.out.println("2. Electronics");
        System.out.print("Type: ");
        int typeChoice = readIntInput();

        String id = readRequiredString("Product id: ");
        String name = readRequiredString("Product name: ");
        double basePrice = readNonNegativeDouble("Base price: ");
        int quantity = readNonNegativeInt("Quantity: ");

        switch (typeChoice) {
            case 1:
                LocalDate expiryDate = readDate("Expiry date (yyyy-MM-dd): ");
                return new FreshFood(id, name, basePrice, quantity, expiryDate);
            case 2:
                int warrantyMonths = readNonNegativeInt("Warranty months: ");
                return new Electronics(id, name, basePrice, quantity, warrantyMonths);
            default:
                throw new IllegalArgumentException("Unsupported product type. Please choose 1 or 2.");
        }
    }

    private String readRequiredString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Value is required. Please try again.");
        }
    }

    private int readNonNegativeInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(raw);
                if (value < 0) {
                    System.out.println("Value must be >= 0.");
                    continue;
                }
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    private double readNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(raw);
                if (value < 0) {
                    System.out.println("Value must be >= 0.");
                    continue;
                }
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                return LocalDate.parse(raw);
            } catch (DateTimeParseException ex) {
                System.out.println("Invalid date format. Use yyyy-MM-dd.");
            }
        }
    }
}