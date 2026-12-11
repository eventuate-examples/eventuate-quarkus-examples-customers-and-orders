package net.chrisrichardson.eventstore.examples.customersandorders.ordershistoryviewservice.backend;

import jakarta.inject.Singleton;

@Singleton
public class OrderHistoryViewBackendFactory {

  @Singleton
  public OrderHistoryViewWorkflow orderHistoryViewWorkflow(OrderHistoryViewService service) {
    return new OrderHistoryViewWorkflow(service);
  }
}
