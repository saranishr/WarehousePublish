// package com.examly.springapp.controller;

// import com.examly.springapp.model.InventoryTransaction;
// import com.examly.springapp.service.InventoryService;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;
// import java.util.Map;

// @RestController
// @RequestMapping("/api/inventory")
// @CrossOrigin
// public class InventoryController {

//     private final InventoryService service;

//     public InventoryController(InventoryService service) {
//         this.service = service;
//     }

//     // Get all inventory transactions
//     @GetMapping("/transactions")
//     public List<InventoryTransaction> getAllTransactions() {
//         return service.getAllTransactions();
//     }

//     // Adjust stock (IN or OUT)
//     @PostMapping("/adjust")
//     public InventoryTransaction adjustStock(@RequestBody Map<String, String> request) {
//         Long productId = Long.parseLong(request.get("productId"));
//         String type = request.get("transactionType");
//         int quantity = Integer.parseInt(request.get("quantity"));

//         return service.adjustStock(productId, type, quantity);
//     }
// }
package com.examly.springapp.controller;

import com.examly.springapp.model.InventoryTransaction;
import com.examly.springapp.model.Product;
import com.examly.springapp.service.InventoryTransactionService;
import com.examly.springapp.exception.ResourceNotFoundException;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")

public class InventoryTransactionController {

    @Autowired
    private InventoryTransactionService transactionService;

    @PostMapping("/adjust")
    public ResponseEntity<?> adjustStock(@Valid @RequestBody InventoryTransaction transaction) {
        try {
            Product updatedProduct = transactionService.adjustStock(transaction);
            return ResponseEntity.ok(updatedProduct);
        } catch (ResourceNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", ex.getMessage()));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
        }
    }

    @GetMapping("/transactions")
    public List<InventoryTransaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }
}
