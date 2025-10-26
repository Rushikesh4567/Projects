package com.college;



import java.io.*;
import java.util.*;


class User implements Serializable {
    String username;
    String password;
    List<String> searchHistory = new ArrayList<>();

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

class Shop implements Serializable {
    String name;
    String address;
    Map<String, Double> inventory = new HashMap<>();

    Shop(String name, String address) {
        this.name = name;
        this.address = address;
    }
}

public class SmartProductLocatorApp {
    static Scanner sc = new Scanner(System.in);
    static Map<String, User> users = new HashMap<>();
    static List<Shop> shops = new ArrayList<>();
    static User currentUser = null;

    static final String USER_FILE = "users.dat";
    static final String SHOP_FILE = "shops.dat";

    public static void main(String[] args) {
        loadUsers();
        loadShops();

        int choice;
        do {
            System.out.println("\n==== Smart Product Locator ====");
            if (currentUser == null) {
                System.out.println("1. Sign Up");
                System.out.println("2. Login");
                System.out.println("0. Exit");
            } else {
                System.out.println("1. Search Product");
                System.out.println("2. View Search History");
                System.out.println("3. Logout");
                System.out.println("0. Exit");
            }
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (currentUser == null) {
                switch (choice) {
                    case 1 -> signUp();
                    case 2 -> login();
                }
            } else {
                switch (choice) {
                    case 1 -> searchProduct();
                    case 2 -> viewHistory();
                    case 3 -> logout();
                }
            }
        } while (choice != 0);

        saveUsers();
        saveShops();

        System.out.println("Thank you for using Smart Product Locator!");
    }

    // 🔹 Sign Up
    static void signUp() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        if (users.containsKey(username)) {
            System.out.println("❌ Username already exists!");
            return;
        }
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        users.put(username, new User(username, password));
        saveUsers();
        System.out.println("✅ Signup successful!");
    }

    // 🔹 Login
    static void login() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        User user = users.get(username);
        if (user != null && user.password.equals(password)) {
            currentUser = user;
            System.out.println("✅ Login successful! Welcome " + username);
        } else {
            System.out.println("❌ Invalid credentials.");
        }
    }

    // 🔹 Logout
    static void logout() {
        System.out.println("👋 Logged out successfully!");
        currentUser = null;
    }

    // 🔹 Search Product with filters
    static void searchProduct() {
        System.out.print("Enter product name: ");
        String productName = sc.nextLine().toLowerCase();
        currentUser.searchHistory.add(productName);
        saveUsers();

        List<Map.Entry<Shop, Double>> results = new ArrayList<>();
        for (Shop shop : shops) {
            if (shop.inventory.containsKey(productName)) {
                results.add(new AbstractMap.SimpleEntry<>(shop, shop.inventory.get(productName)));
            }
        }

        if (results.isEmpty()) {
            System.out.println("❌ Product not found in nearby shops.");
            return;
        }

        int filterChoice;
        do {
            System.out.println("\n-- Filter Options --");
            System.out.println("1. Show All Shops");
            System.out.println("2. Sort by Lowest Price");
            System.out.println("3. Sort by Shop Name");
            System.out.println("4. Compare Prices Across Shops");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            filterChoice = sc.nextInt();
            sc.nextLine();

            switch (filterChoice) {
                case 1 -> displayResults(results);
                case 2 -> {
                    results.sort(Comparator.comparingDouble(Map.Entry::getValue));
                    displayResults(results);
                }
                case 3 -> {
                    results.sort(Comparator.comparing(e -> e.getKey().name));
                    displayResults(results);
                }
                case 4 -> comparePrices(results, productName);
            }
        } while (filterChoice != 0);
    }

    // 🔹 Display product results
    static void displayResults(List<Map.Entry<Shop, Double>> results) {
        System.out.println("\nAvailable in:");
        for (Map.Entry<Shop, Double> entry : results) {
            Shop shop = entry.getKey();
            System.out.println(shop.name + " (" + shop.address + ") - ₹" + entry.getValue());
        }
    }

    // 🔹 Compare prices
    static void comparePrices(List<Map.Entry<Shop, Double>> results, String productName) {
        double minPrice = results.stream().mapToDouble(Map.Entry::getValue).min().getAsDouble();
        double maxPrice = results.stream().mapToDouble(Map.Entry::getValue).max().getAsDouble();

        System.out.println("\n💡 Price Comparison for " + productName + ":");
        System.out.println("Lowest Price: ₹" + minPrice);
        System.out.println("Highest Price: ₹" + maxPrice);
        System.out.println("Price Difference: ₹" + (maxPrice - minPrice));
    }

    // 🔹 View History
    static void viewHistory() {
        System.out.println("📜 Your Search History: " + currentUser.searchHistory);
    }

    // 🔹 Load users from file
    static void loadUsers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USER_FILE))) {
            users = (Map<String, User>) ois.readObject();
        } catch (Exception e) {
            users = new HashMap<>();
        }
    }

    // 🔹 Save users to file
    static void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USER_FILE))) {
            oos.writeObject(users);
        } catch (Exception e) {
            System.out.println("⚠ Error saving users.");
        }
    }

    // 🔹 Load shops from file or seed default data
    static void loadShops() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SHOP_FILE))) {
            shops = (List<Shop>) ois.readObject();
        } catch (Exception e) {
            seedData();
            saveShops();
        }
    }

    // 🔹 Save shops to file
    static void saveShops() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SHOP_FILE))) {
            oos.writeObject(shops);
        } catch (Exception e) {
            System.out.println("⚠ Error saving shops.");
        }
    }

    // 🔹 Seed default shops and products
    static void seedData() {
        Shop s1 = new Shop("Reliance Mart", "MG Road");
        s1.inventory.put("milk", 50.0);
        s1.inventory.put("bread", 30.0);

        Shop s2 = new Shop("D-Mart", "Central Plaza");
        s2.inventory.put("milk", 48.0);
        s2.inventory.put("eggs", 60.0);

        Shop s3 = new Shop("Big Bazaar", "Station Road");
        s3.inventory.put("bread", 32.0);
        s3.inventory.put("butter", 120.0);

        shops.add(s1);
        shops.add(s2);
        shops.add(s3);
    }
}
