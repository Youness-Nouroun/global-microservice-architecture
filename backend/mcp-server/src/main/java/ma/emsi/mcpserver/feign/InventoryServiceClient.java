package ma.emsi.mcpserver.feign;

import ma.emsi.mcpserver.dto.Product;
import ma.emsi.mcpserver.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service", url = "http://localhost:8082")
public interface InventoryServiceClient {
    @GetMapping("/api/products")
    ProductResponse getAllProducts();

    @GetMapping("/api/products/{id}")
    Product getProductById(@PathVariable("id") String id);
}
