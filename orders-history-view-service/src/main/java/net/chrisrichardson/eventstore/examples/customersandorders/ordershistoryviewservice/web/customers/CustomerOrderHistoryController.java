package net.chrisrichardson.eventstore.examples.customersandorders.ordershistoryviewservice.web.customers;

import net.chrisrichardson.eventstore.examples.customersandorders.ordershistorycommon.CustomerView;
import net.chrisrichardson.eventstore.examples.customersandorders.ordershistoryviewservice.backend.CustomerViewRepository;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

@Path(value = "/customers")
public class CustomerOrderHistoryController {

  @Inject
  CustomerViewRepository customerViewRepository;

  @Path("/{customerId}")
  @GET
  public CustomerView getCustomer(@PathParam("customerId") String customerId) {
    CustomerView customer = customerViewRepository.findById(customerId);

    if (customer == null)
      throw new WebApplicationException(Response.Status.NOT_FOUND);
    else
      return customer;
  }
}
