// package com.examly.springapp.service;

// import com.examly.springapp.model.InventoryTransaction;
// import com.examly.springapp.model.Product;
// import com.examly.springapp.repository.InventoryTransactionRepository;
// import com.examly.springapp.repository.ProductRepository;
// import com.examly.springapp.exception.ResourceNotFoundException;
// import org.springframework.stereotype.Service;

// import java.util.Date;
// import java.util.List;

// @Service
// public class InventoryService {

//     private final InventoryTransactionRepository txnRepo;
//     private final ProductRepository productRepo;

//     public InventoryService(InventoryTransactionRepository txnRepo, ProductRepository productRepo) {
//         this.txnRepo = txnRepo;
//         this.productRepo = productRepo;
//     }

//     public List<InventoryTransaction> getAllTransactions() {
//         return txnRepo.findAll();
//     }

//     public InventoryTransaction adjustStock(Long productId, String type, int qty) {
//         Product product = productRepo.findById(productId)
//             .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + productId));

//         if ("OUT".equalsIgnoreCase(type) && product.getQuantity() < qty) {
//             throw new IllegalArgumentException("Insufficient stock to perform transaction.");
//         }

//         int newQty = "IN".equalsIgnoreCase(type) ? product.getQuantity() + qty : product.getQuantity() - qty;
//         product.setQuantity(newQty);
//         productRepo.save(product);

//         InventoryTransaction txn = new InventoryTransaction();
//         txn.setProduct(product);
//         txn.setTransactionType(type);
//         txn.setQuantity(qty);
//         txn.setDate(new Date());

//         return txnRepo.save(txn);
//     }
// }
package com.examly.springapp.service;

import com.examly.springapp.model.InventoryTransaction;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.InventoryTransactionRepository;
import com.examly.springapp.repository.ProductRepository;
import com.examly.springapp.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventoryTransactionService {

    @Autowired
    private InventoryTransactionRepository transactionRepo;

    @Autowired
    private ProductRepository productRepo;

    public Product adjustStock(@Valid InventoryTransaction tx) {
        Product product = productRepo.findById(tx.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        int currentQty = product.getQuantityInStock();
        int adjustQty = tx.getQuantity();
        String type = tx.getTransactionType();

        if (type == null) {
            throw new IllegalArgumentException("Transaction type cannot be null");
        }

        if (type.equalsIgnoreCase("STOCK_IN")) {
            product.setQuantityInStock(currentQty + adjustQty);
        } else if (type.equalsIgnoreCase("STOCK_OUT")) {
            if (currentQty < adjustQty) {
                throw new IllegalArgumentException("Insufficient stock");
            }
            product.setQuantityInStock(currentQty - adjustQty);
        } else {
            throw new IllegalArgumentException("Invalid transaction type: must be STOCK_IN or STOCK_OUT");
        }

        productRepo.save(product);
        tx.setTransactionDate(LocalDateTime.now());
        transactionRepo.save(tx);

        return product;
    }

    public List<InventoryTransaction> getAllTransactions() {
        return transactionRepo.findAll();
    }
}
