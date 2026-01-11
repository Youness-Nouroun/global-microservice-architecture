package ma.emsi.mcpserver.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductResponse {
    private EmbeddedProduct _embedded;

    public List<Product> getContent() {
        return _embedded == null ? List.of() : _embedded.products;
    }

    public void set_embedded(EmbeddedProduct _embedded) {
        this._embedded = _embedded;
    }

    public static class EmbeddedProduct {
        public List<Product> products;
    }
}
