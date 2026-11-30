package ma.exam.analytics;
import ma.exam.contracts.DomainEvents.OrderCreatedKafkaMessage; import ma.exam.contracts.DomainEvents.AnalyticsWindowResult;
import org.apache.kafka.common.serialization.Serdes; import org.apache.kafka.streams.KeyValue; import org.apache.kafka.streams.StreamsBuilder; import org.apache.kafka.streams.kstream.*; import org.apache.kafka.streams.state.WindowStore;
import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration; import org.springframework.kafka.annotation.EnableKafkaStreams; import org.springframework.kafka.support.serializer.JsonSerde;
import java.time.Duration;
@Configuration @EnableKafkaStreams public class OrdersAnalyticsTopology {
 @Bean public KStream<String,OrderCreatedKafkaMessage> ordersTopology(StreamsBuilder builder){
  JsonSerde<OrderCreatedKafkaMessage> orderSerde=new JsonSerde<>(OrderCreatedKafkaMessage.class);
  JsonSerde<OrdersWindowAggregate> aggregateSerde=new JsonSerde<>(OrdersWindowAggregate.class);
  JsonSerde<AnalyticsWindowResult> resultSerde=new JsonSerde<>(AnalyticsWindowResult.class);
  KStream<String,OrderCreatedKafkaMessage> orders=builder.stream("orders-created",Consumed.with(Serdes.String(),orderSerde));
  KTable<Windowed<String>,OrdersWindowAggregate> windows=orders
    .selectKey((key,value)->"all-orders")
    .groupByKey(Grouped.with(Serdes.String(),orderSerde))
    .windowedBy(TimeWindows.ofSizeWithNoGrace(Duration.ofSeconds(5)))
    .aggregate(OrdersWindowAggregate::new,
      (key,order,aggregate)->aggregate.add(order.totalAmount()),
      Materialized.<String,OrdersWindowAggregate,WindowStore<org.apache.kafka.common.utils.Bytes,byte[]>>as("orders-5-seconds-store")
        .withKeySerde(Serdes.String()).withValueSerde(aggregateSerde));
  windows.toStream().map((windowed,value)->KeyValue.pair("latest",
    new AnalyticsWindowResult(windowed.window().start(),windowed.window().end(),value.getOrderCount(),value.getTotalAmount())))
    .to("orders-analytics",Produced.with(Serdes.String(),resultSerde));
  return orders;
 }
}
