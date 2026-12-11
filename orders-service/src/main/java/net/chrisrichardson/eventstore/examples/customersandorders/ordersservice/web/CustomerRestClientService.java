package net.chrisrichardson.eventstore.examples.customersandorders.ordersservice.web;


import net.chrisrichardson.eventstore.examples.customersandorders.customerscommon.CreateCustomerRequest;
import net.chrisrichardson.eventstore.examples.customersandorders.customerscommon.CreateCustomerResponse;
import net.chrisrichardson.eventstore.examples.customersandorders.customerscommon.GetCustomerResponse;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/customers")
@RegisterRestClient(configKey="customer-api")
public interface CustomerRestClientService {

  @Path("/{customerId}")
  @GET
  GetCustomerResponse getCustomer(@PathParam("customerId") String customerId);

  @POST
  CreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest);
}
