// package com.examly.springapp.model;

// import jakarta.persistence.*;
// import java.util.Date;

// @Entity
// public class InventoryTransaction {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long transactionId;

//     private String transactionType;  // IN or OUT
//     private int quantity;
//     private Date date;

//     @ManyToOne
//     @JoinColumn(name = "product_id")
//     private Product product;

//     // Getters and Setters

//     public Long getTransactionId() {
//         return transactionId;
//     }

//     public void setTransactionId(Long transactionId) {
//         this.transactionId = transactionId;
//     }

//     public String getTransactionType() {
//         return transactionType;
//     }

//     public void setTransactionType(String transactionType) {
//         this.transactionType = transactionType;
//     }

//     public int getQuantity() {
//         return quantity;
//     }

//     public void setQuantity(int quantity) {
//         this.quantity = quantity;
//     }

//     public Date getDate() {
//         return date;
//     }

//     public void setDate(Date date) {
//         this.date = date;
//     }

//     public Product getProduct() {
//         return product;
//     }

//     public void setProduct(Product product) {
//         this.product = product;
//     }
// }
package com.examly.springapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class InventoryTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private int quantity;
    private String transactionType; // STOCK_IN or STOCK_OUT
    private LocalDateTime transactionDate;
    private String notes;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getTransactionType() {
        return transactionType;
    }
    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }
    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
}
