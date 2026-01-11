package ma.emsi.mcpserver.dto;

import java.util.Collection;
import java.util.Date;

public record Bill(String id, Date billingDate, String customerId, Collection<ProductItem> productItems) {
}
