package com.college;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.HashMap;										



public class SmartProductLocatorGUI extends JFrame 
{
    private static final long serialVersionUID = 1L;
    // Data
    static Map<String, User> users = new HashMap<String, User>();
    static List<Shop> shops = new ArrayList<Shop>();
    static User currentUser = null;

    // GUI Components
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    private JTextField loginUserField, signupUserField, searchField;
    private JPasswordField loginPassField, signupPassField;
    private JTextArea outputArea = new JTextArea(12, 40);

    public SmartProductLocatorGUI()
    {
        setTitle("Smart Product Locator");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel loginPanel = buildLoginPanel();
        JPanel signupPanel = buildSignupPanel();
        JPanel appPanel = buildAppPanel();

        mainPanel.add(loginPanel, "Login");
        mainPanel.add(signupPanel, "Signup");
        mainPanel.add(appPanel, "App");
        add(mainPanel);

        cardLayout.show(mainPanel, "Login");
    }
    private JPanel buildLoginPanel() 
    {
    	
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Login - Enter Username and Password");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        panel.add(new JLabel("Username:"), gbc);
        loginUserField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(loginUserField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Password:"), gbc);
        loginPassField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(loginPassField, gbc);

        gbc.gridy++; gbc.gridx = 0; gbc.gridwidth = 2;
        JPanel btns = new JPanel();
        JButton loginBtn = new JButton("Login");
        JButton toSignupBtn = new JButton("Go to Signup");
        btns.add(loginBtn);
        btns.add(toSignupBtn);
        panel.add(btns, gbc);

        loginBtn.addActionListener(e -> login());
        toSignupBtn.addActionListener(e -> cardLayout.show(mainPanel, "Signup"));

        return panel;
    }

    private JPanel buildSignupPanel() 
    {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Signup - Create Account");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        panel.add(new JLabel("Username:"), gbc);
        signupUserField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(signupUserField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Password:"), gbc);
        signupPassField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(signupPassField, gbc);

        gbc.gridy++; gbc.gridx = 0; gbc.gridwidth = 2;
        JPanel btns = new JPanel();
        JButton signupBtn = new JButton("Signup");
        JButton backBtn = new JButton("Back to Login");
        btns.add(signupBtn);
        btns.add(backBtn);
        panel.add(btns, gbc);

        signupBtn.addActionListener(e -> signup());
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Login"));

        return panel;
    }


    private JPanel buildAppPanel() 
    {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel topPanel = new JPanel();

        searchField = new JTextField(15);
        JButton searchBtn = new JButton("Search");
        JButton historyBtn = new JButton("View History");
        JButton clearHistoryBtn = new JButton("Clear History");
        JButton viewShopsBtn = new JButton("View Shops");
        JButton addShopBtn = new JButton("Add Shop");
        JButton logoutBtn = new JButton("Logout");

        searchBtn.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            { searchProduct(); }
        });
        historyBtn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            { showHistory(); }
        });
        clearHistoryBtn.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            { clearHistory(); }
        });
        viewShopsBtn.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            { viewAllShops(); }
        });
        addShopBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) 
            { addShop(); }
        });
        logoutBtn.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                currentUser = null;
                JOptionPane.showMessageDialog(null, "Logged out!");
                cardLayout.show(mainPanel, "Login");
            }
        });

        topPanel.add(searchField);
        topPanel.add(searchBtn);
        topPanel.add(historyBtn);
        topPanel.add(clearHistoryBtn);
        topPanel.add(viewShopsBtn);
        topPanel.add(addShopBtn);
        topPanel.add(logoutBtn);

        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void login() 
    {
    	
        String username = loginUserField.getText().trim();
        String password = new String(loginPassField.getPassword());
        User user = users.get(username);

        if (user != null && user.password.equals(password)) 
        {
            currentUser = user;
            JOptionPane.showMessageDialog(this, "Welcome " + username);
            cardLayout.show(mainPanel, "App");
        } 
        else 
        {
            JOptionPane.showMessageDialog(this, "Invalid credentials!");
        }
        
       
    }

    private void signup() 
    {
        String username = signupUserField.getText().trim();
        String password = new String(signupPassField.getPassword());

        if (username.isEmpty() || password.isEmpty()) 
        {
            JOptionPane.showMessageDialog(this, "Provide username and password!");
            return;
        }
        if (users.containsKey(username)) 
        {
            JOptionPane.showMessageDialog(this, "Username already exists!");
            return;
        }
        users.put(username, new User(username, password));
        JOptionPane.showMessageDialog(this, "Signup successful! You can login now.");
        cardLayout.show(mainPanel, "Login");
        
       
    }

    private void searchProduct() 
    {
        if (currentUser == null) 
        {
            JOptionPane.showMessageDialog(this, "Please login first!");
            return;
        }
        String productName = searchField.getText().trim().toLowerCase();
        if (productName.isEmpty()) 
        {
            JOptionPane.showMessageDialog(this, "Enter a product name!");
            return;
        }
        currentUser.searchHistory.add(productName);
        List<Map.Entry<Shop, Double>> results = new ArrayList<Map.Entry<Shop, Double>>();
        for (Shop shop : shops) 
        {
            if (shop.inventory.containsKey(productName)) 
            {
                results.add(new AbstractMap.SimpleEntry<Shop, Double>(shop, shop.inventory.get(productName)));
            }
        }
        outputArea.setText("");
        if (results.isEmpty()) 
        {
            outputArea.append("Product not found in nearby shops.\n");
            return;
        }
        Collections.sort(results, new Comparator<Map.Entry<Shop, Double>>() 
        {
            public int compare(Map.Entry<Shop, Double> e1, Map.Entry<Shop, Double> e2) 
            {
                return e1.getValue().compareTo(e2.getValue());
            }
        });
        outputArea.append("✅ Product found in:\n");
        for (Map.Entry<Shop, Double> entry : results) 
        {
            Shop shop = entry.getKey();
            outputArea.append(shop.name + " (" + shop.address + ") - ₹" + entry.getValue() + "\n");
        }
    }

    private void showHistory() 
    {
        if (currentUser != null) 
        {
            outputArea.setText("Your Search History:\n" + currentUser.searchHistory);
        }
    }

    private void clearHistory() 
    {
        if (currentUser != null) 
        {
            currentUser.searchHistory.clear();
            JOptionPane.showMessageDialog(this, "Search history cleared!");
        }
    }

    private void viewAllShops() 
    {
        outputArea.setText("Available Shops and Products:\n");
        for (Shop shop : shops) 
        {
            outputArea.append("\n" + shop.name + " (" + shop.address + "):\n");
            for (Map.Entry<String, Double> entry : shop.inventory.entrySet()) 
            {
                outputArea.append(" - " + entry.getKey() + ": ₹" + entry.getValue() + "\n");
            }
        }
    }

    private void addShop() 
    {
        String name = JOptionPane.showInputDialog(this, "Enter shop name:");
        String address = JOptionPane.showInputDialog(this, "Enter shop address:");
        if (name == null || name.trim().isEmpty() || address == null || address.trim().isEmpty()) 
        {
            JOptionPane.showMessageDialog(this, "Shop name/address cannot be empty!");
            return;
        }
        Shop newShop = new Shop(name, address);

        while (true) 
        {
            String product = JOptionPane.showInputDialog(this, "Enter product name (or type 'done' to finish):");
            if (product == null || product.equalsIgnoreCase("done")) break;
            String priceStr = JOptionPane.showInputDialog(this, "Enter price for " + product + ":");
            try {
                double price = Double.parseDouble(priceStr);
                newShop.inventory.put(product.toLowerCase(), price);
            } 
            catch (Exception ex) 
            {
                JOptionPane.showMessageDialog(this, "Invalid price entered!");
            }
        }
        shops.add(newShop);
        JOptionPane.showMessageDialog(this, "Shop added successfully!");
    }

    private static void seedData() 
    {
        Shop s1 = new Shop("Reliance Mart", "MG Road");
        s1.inventory.put("milk", 50.0);
        s1.inventory.put("bread", 30.0);

        Shop s2 = new Shop("D-Mart", "Central Plaza");
        s2.inventory.put("milk", 48.0);
        s2.inventory.put("eggs", 60.0);

        Shop s3 = new Shop("Big Bazaar", "Station Road");
        s3.inventory.put("bread", 32.0);
        s3.inventory.put("butter", 120.0);

        Shop s4 = new Shop("Shree general stores","Rajwada chowk");
        s4.inventory.put("Dal", 40.0);
        s4.inventory.put("Atta", 50.0);
       
        Shop s5 = new Shop("digu kirana Stores","Sangamnagar");
        s5.inventory.put("Chips",10.0);
        s5.inventory.put("Ice-cream",20.0);
        
        Shop s6 = new Shop("Rushi's stores","Jaysingpur");
        s6.inventory.put("Chips",10.0);
        s6.inventory.put("Ice-cream",20.0);
        s6.inventory.put("curd",15.0);
        s6.inventory.put("Paneer",20.0);
        s6.inventory.put("Cheese",30.0);
        s6.inventory.put("Butter",50.0);
        s6.inventory.put("Biscuits",10.0);
        s6.inventory.put("Soft drink",20.0);
        s6.inventory.put("Honey",50.0);
        s6.inventory.put("Noodles",20.0);
        
        shops.add(s1);
        shops.add(s2);
        shops.add(s3);
        shops.add(s4);
        shops.add(s5);
        shops.add(s6);
    }

    public static void main(String[] args) 
    {
        seedData(); 
        SwingUtilities.invokeLater(new Runnable() 
        {
            public void run() 
            {
                SmartProductLocatorGUI gui = new SmartProductLocatorGUI();
                gui.setVisible(true);
            }
        });
    }
}  