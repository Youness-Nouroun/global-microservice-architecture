package ma.emsi.mcpserver.tools;

import ma.emsi.mcpserver.dto.Bill;
import ma.emsi.mcpserver.dto.Customer;
import ma.emsi.mcpserver.dto.Employee;
import ma.emsi.mcpserver.dto.Product;
import ma.emsi.mcpserver.feign.BillingServiceClient;
import ma.emsi.mcpserver.feign.CustomerServiceClient;
import ma.emsi.mcpserver.feign.InventoryServiceClient;
import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class McpTools {

    private final CustomerServiceClient customerServiceClient;
    private final InventoryServiceClient inventoryServiceClient;
    private final BillingServiceClient billingServiceClient;

    public McpTools(CustomerServiceClient customerServiceClient,
            InventoryServiceClient inventoryServiceClient,
            BillingServiceClient billingServiceClient) {
        this.customerServiceClient = customerServiceClient;
        this.inventoryServiceClient = inventoryServiceClient;
        this.billingServiceClient = billingServiceClient;
    }

    @McpTool(name = "getEmployee", description = "Get information about a given employee")
    public Employee getEmployee(@McpArg(description = "The employee name") String name) {
        return new Employee(name, 12300, 4);
    }

    @McpTool(description = "Get All Employees")
    public List<Employee> getAllEmployees() {
        return List.of(
                new Employee("Hassan", 12300, 4),
                new Employee("Mohamed", 34000, 1),
                new Employee("Imane", 23000, 10));
    }

    // --- Customer Service Tools ---
    @McpTool(name = "getAllCustomers", description = "Get all customers from the Customer Service")
    public List<Customer> getAllCustomers() {
        return customerServiceClient.getAllCustomers().getContent();
    }

    @McpTool(name = "getCustomerById", description = "Get a customer by ID")
    public Customer getCustomerById(@McpArg(description = "Customer ID") String id) {
        return customerServiceClient.getCustomerById(id);
    }

    // --- Inventory Service Tools ---
    @McpTool(name = "getAllProducts", description = "Get all products from the Inventory Service")
    public List<Product> getAllProducts() {
        return inventoryServiceClient.getAllProducts().getContent();
    }

    @McpTool(name = "getProductById", description = "Get a product by ID")
    public Product getProductById(@McpArg(description = "Product ID") String id) {
        return inventoryServiceClient.getProductById(id);
    }

    // --- Billing Service Tools ---
    @McpTool(name = "getAllBills", description = "Get all bills from the Billing Service")
    public List<Bill> getAllBills() {
        return billingServiceClient.getAllBills().getContent();
    }

    @McpTool(name = "getBillById", description = "Get a bill by ID")
    public Bill getBillById(@McpArg(description = "Bill ID") String id) {
        return billingServiceClient.getBillById(id);
    }
}