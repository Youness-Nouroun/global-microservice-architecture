package ma.emsi.mcpserver.feign;

import ma.emsi.mcpserver.dto.Bill;
import ma.emsi.mcpserver.dto.BillResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "billing-service", url = "http://localhost:8083")
public interface BillingServiceClient {
    @GetMapping("/api/bills")
    BillResponse getAllBills();

    @GetMapping("/api/bills/{id}")
    Bill getBillById(@PathVariable("id") String id);
}
