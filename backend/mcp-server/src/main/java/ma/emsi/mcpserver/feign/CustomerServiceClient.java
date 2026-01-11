package ma.emsi.mcpserver.feign;

import ma.emsi.mcpserver.dto.Customer;
import ma.emsi.mcpserver.dto.CustomerResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service", url = "http://localhost:8081")
public interface CustomerServiceClient {
    @GetMapping("/api/customers")
    CustomerResponse getAllCustomers();

    @GetMapping("/api/customers/{id}")
    Customer getCustomerById(@PathVariable("id") String id);
}
