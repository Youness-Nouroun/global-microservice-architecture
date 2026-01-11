package ma.emsi.mcpserver.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BillResponse {
    private EmbeddedBill _embedded;

    public List<Bill> getContent() {
        return _embedded == null ? List.of() : _embedded.bills;
    }

    public void set_embedded(EmbeddedBill _embedded) {
        this._embedded = _embedded;
    }

    public static class EmbeddedBill {
        public List<Bill> bills;
    }
}
