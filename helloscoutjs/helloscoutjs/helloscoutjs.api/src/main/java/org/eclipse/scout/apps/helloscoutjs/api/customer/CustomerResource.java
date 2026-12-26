package org.eclipse.scout.apps.helloscoutjs.api.customer;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.scout.apps.helloscoutjs.core.customer.CustomerService;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerDo;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerResponse;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerRestrictionDo;
import org.eclipse.scout.rt.api.data.table.MaxResultsHelper;
import org.eclipse.scout.rt.platform.BEANS;
import org.eclipse.scout.rt.rest.IRestResource;

import java.util.List;
import java.util.stream.Collectors;

@Path("customers")
public class CustomerResource implements IRestResource {

  @GET
  @Path("/{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public CustomerResponse getById(@PathParam("id") String id) {
    return BEANS.get(CustomerService.class)
        .getById(id)
        .map(item -> BEANS.get(CustomerResponse.class).withItem(item))
        .orElseGet(CustomerResponse::new);
  }

  @POST
  @Path("list")
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  public CustomerResponse list(CustomerRestrictionDo restrictions) {
    MaxResultsHelper.ResultLimiter limiter = BEANS.get(MaxResultsHelper.class).limiter(restrictions);
    List<CustomerDo> customers = BEANS.get(CustomerService.class)
      .list(restrictions, limiter.getQueryLimit())
      .collect(Collectors.toList());
    CustomerResponse response = BEANS.get(CustomerResponse.class);
    return response.withItems(limiter.limit(customers, response));
  }

  @PUT
  @Path("/{id}")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public CustomerResponse store(@PathParam("id") String id, CustomerDo customer) {
    return BEANS.get(CustomerResponse.class)
        .withItem(BEANS.get(CustomerService.class).store(id, customer));
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public CustomerResponse create(CustomerDo customer) {
    return BEANS.get(CustomerResponse.class)
        .withItem(BEANS.get(CustomerService.class).create(customer));
  }

  @DELETE
  @Path("/{id}")
  @Consumes(MediaType.APPLICATION_JSON)
  public void remove(@PathParam("id") String id) {
    BEANS.get(CustomerService.class).remove(id);
  }
}
