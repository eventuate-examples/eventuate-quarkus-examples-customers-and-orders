package net.chrisrichardson.eventstore.examples.customersandorders.ordershistoryviewservice.web.orders;

import net.chrisrichardson.eventstore.examples.customersandorders.ordershistorycommon.OrderView;
import net.chrisrichardson.eventstore.examples.customersandorders.ordershistoryviewservice.backend.OrderViewRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

@Path(value = "/orders")
public class OrderViewController {

  @Inject
  OrderViewRepository orderViewRepository;

  @Path("/{orderId}")
  @GET
  public OrderView getOrder(@PathParam("orderId") String orderId) {
    OrderView ov = orderViewRepository.findById(orderId);

    if (ov == null) {
      throw new WebApplicationException(Response.Status.NOT_FOUND);
    } else {
      return ov;
    }
  }
}
