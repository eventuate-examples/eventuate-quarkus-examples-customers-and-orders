package net.chrisrichardson.eventstore.examples.customersandorders.e2etests;


import net.chrisrichardson.eventstore.examples.customersandorders.ordershistorycommon.OrderView;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/orders")
@RegisterRestClient(configKey="order-view-api")
public interface OrderViewRestClientService {
  @Path("/{orderId}")
  @GET
  OrderView getOrder(@PathParam("orderId") String orderId);
}
