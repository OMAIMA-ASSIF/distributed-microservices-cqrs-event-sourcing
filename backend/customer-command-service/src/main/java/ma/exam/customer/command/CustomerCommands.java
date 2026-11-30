package ma.exam.customer.command;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import java.util.UUID;
public final class CustomerCommands {
 private CustomerCommands() {}
 public record CreateCustomerCommand(@TargetAggregateIdentifier UUID id, String name, String address, String email, String phone) {}
 public record UpdateCustomerCommand(@TargetAggregateIdentifier UUID id, String name, String address, String email, String phone) {}
}
