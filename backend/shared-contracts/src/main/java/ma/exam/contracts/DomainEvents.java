package ma.exam.contracts;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/** Contrats d'événements échangés entre bounded contexts. Ne contient aucune entité JPA. */
public final class DomainEvents {
    private DomainEvents() {}

    public enum ProductStatus { AVAILABLE, OUT_OF_STOCK, IN_PRODUCTION, DISCONTINUED }
    public enum OrderStatus { CREATED, ACTIVATED, ABANDONED, IN_PREPARATION, SHIPPED, DELIVERED }

    public record CustomerCreatedEvent(UUID id, String name, String address, String email, String phone) {}
    public record CustomerUpdatedEvent(UUID id, String name, String address, String email, String phone) {}

    public record CategoryCreatedEvent(UUID id, String name, String description) {}
    public record ProductCreatedEvent(UUID id, String name, BigDecimal price, int stockQuantity,
                                      ProductStatus status, UUID categoryId) {}
    public record ProductStockChangedEvent(UUID id, int stockQuantity, ProductStatus status) {}
    public record ProductStatusChangedEvent(UUID id, ProductStatus status) {}

    public record OrderLineData(UUID id, UUID productId, int quantity, BigDecimal unitPrice, BigDecimal discount) {
        public BigDecimal subtotal() {
            return unitPrice.multiply(BigDecimal.valueOf(quantity)).subtract(discount == null ? BigDecimal.ZERO : discount);
        }
    }
    public record OrderCreatedEvent(UUID id, UUID customerId, LocalDateTime orderDate,
                                    LocalDateTime deliveryDate, String deliveryAddress,
                                    List<OrderLineData> lines, BigDecimal totalAmount) {}
    public record OrderActivatedEvent(UUID id) {}
    public record OrderAbandonedEvent(UUID id) {}
    public record OrderPreparationStartedEvent(UUID id) {}
    public record OrderShippedEvent(UUID id) {}
    public record OrderDeliveredEvent(UUID id) {}

    /** Message d'intégration Kafka : version stable et minimale de l'événement métier. */
    public record OrderCreatedKafkaMessage(UUID orderId, BigDecimal totalAmount, LocalDateTime orderDate) {}

    /** Résultat d'une fenêtre Kafka Streams. */
    public record AnalyticsWindowResult(long windowStartEpochMs, long windowEndEpochMs,
                                        long orderCount, BigDecimal totalAmount) {}
}
