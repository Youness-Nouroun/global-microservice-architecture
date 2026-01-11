package ma.emsi.mcpserver.web;

import ma.emsi.mcpserver.dto.Bill;
import ma.emsi.mcpserver.dto.Customer;
import ma.emsi.mcpserver.dto.Product;
import ma.emsi.mcpserver.feign.BillingServiceClient;
import ma.emsi.mcpserver.feign.CustomerServiceClient;
import ma.emsi.mcpserver.feign.InventoryServiceClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {

    private final CustomerServiceClient customerServiceClient;
    private final InventoryServiceClient inventoryServiceClient;
    private final BillingServiceClient billingServiceClient;

    public TestController(CustomerServiceClient customerServiceClient,
            InventoryServiceClient inventoryServiceClient,
            BillingServiceClient billingServiceClient) {
        this.customerServiceClient = customerServiceClient;
        this.inventoryServiceClient = inventoryServiceClient;
        this.billingServiceClient = billingServiceClient;
    }

    // --- Customer Tests ---
    @GetMapping("/customers")
    public List<Customer> testGetAllCustomers() {
        return customerServiceClient.getAllCustomers().getContent();
    }

    @GetMapping("/customers/{id}")
    public Customer testGetCustomerById(@PathVariable String id) {
        return customerServiceClient.getCustomerById(id);
    }

    // --- Inventory Tests ---
    @GetMapping("/products")
    public Object testGetAllProducts() {
        try {
            return inventoryServiceClient.getAllProducts().getContent();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    @GetMapping("/products/{id}")
    public Object testGetProductById(@PathVariable String id) {
        try {
            return inventoryServiceClient.getProductById(id);
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // --- Billing Tests ---
    @GetMapping("/bills")
    public List<Bill> testGetAllBills() {
        return billingServiceClient.getAllBills().getContent();
    }

    @GetMapping("/bills/{id}")
    public Bill testGetBillById(@PathVariable String id) {
        return billingServiceClient.getBillById(id);
    }
}
