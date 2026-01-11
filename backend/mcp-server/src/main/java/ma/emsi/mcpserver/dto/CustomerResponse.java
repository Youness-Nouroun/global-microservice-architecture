package ma.emsi.mcpserver.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomerResponse {
    private EmbeddedCustomer _embedded;

    public List<Customer> getContent() {
        return _embedded == null ? List.of() : _embedded.customers;
    }

    public void set_embedded(EmbeddedCustomer _embedded) {
        this._embedded = _embedded;
    }

    public static class EmbeddedCustomer {
        public List<Customer> customers;
    }
}
