// package com.examly.springapp.model;

// import jakarta.persistence.*;
// import java.util.List;

// @Entity
// public class Product {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long productId;

//     private String name;
//     private String category;
//     private double price;
//     private int quantity;
//     private String location;

//     @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
//     private List<InventoryTransaction> transactions;

//     // Getters and Setters

//     public Long getProductId() {
//         return productId;
//     }

//     public void setProductId(Long productId) {
//         this.productId = productId;
//     }

//     public String getName() {
//         return name;
//     }

//     public void setName(String name) {
//         this.name = name;
//     }

//     public String getCategory() {
//         return category;
//     }

//     public void setCategory(String category) {
//         this.category = category;
//     }

//     public double getPrice() {
//         return price;
//     }

//     public void setPrice(double price) {
//         this.price = price;
//     }

//     public int getQuantity() {
//         return quantity;
//     }

//     public void setQuantity(int quantity) {
//         this.quantity = quantity;
//     }

//     public String getLocation() {
//         return location;
//     }

//     public void setLocation(String location) {
//         this.location = location;
//     }

//     public List<InventoryTransaction> getTransactions() {
//         return transactions;
//     }

//     public void setTransactions(List<InventoryTransaction> transactions) {
//         this.transactions = transactions;
//     }
//     public Product(){
        
//     }
// }
package com.examly.springapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @NotBlank(message = "Product name is mandatory")
    private String productName;

    @NotBlank(message = "Description is mandatory")
    private String description;

    @NotBlank(message = "Category is mandatory")
    private String category;

    @Positive(message = "Price must be positive")
    private double price;

    @Min(value = 0, message = "Quantity must be non-negative")
    private int quantityInStock;

    private String location;

    public Product() {
    }

    public Product(Long productId, String productName, String description, String category, double price, int quantityInStock, String location) {
        this.productId = productId;
        this.productName = productName;
        this.description = description;
        this.category = category;
        this.price = price;
        this.quantityInStock = quantityInStock;
        this.location = location;
    }

    public Long getProductId() {
        return productId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }
    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
}
