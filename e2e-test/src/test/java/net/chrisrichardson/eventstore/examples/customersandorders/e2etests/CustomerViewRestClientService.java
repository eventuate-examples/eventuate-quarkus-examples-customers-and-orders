package net.chrisrichardson.eventstore.examples.customersandorders.e2etests;


import net.chrisrichardson.eventstore.examples.customersandorders.ordershistorycommon.CustomerView;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/customers")
@RegisterRestClient(configKey="customer-view-api")
public interface CustomerViewRestClientService {

  @Path("/{customerId}")
  @GET
  CustomerView getCustomer(@PathParam("customerId") String customerId);
}
