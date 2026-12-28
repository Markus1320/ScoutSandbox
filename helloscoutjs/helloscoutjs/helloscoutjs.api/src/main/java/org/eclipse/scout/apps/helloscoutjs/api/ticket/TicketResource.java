package org.eclipse.scout.apps.helloscoutjs.api.ticket;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.scout.apps.helloscoutjs.core.ticket.TicketService;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketDo;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketResponse;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketRestrictionDo;
import org.eclipse.scout.rt.api.data.table.MaxResultsHelper;
import org.eclipse.scout.rt.platform.BEANS;
import org.eclipse.scout.rt.rest.IRestResource;

import java.util.List;
import java.util.stream.Collectors;

@Path("tickets")
public class TicketResource implements IRestResource {

  @GET
  @Path("/{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public TicketResponse getById(@PathParam("id") String id) {
    return BEANS.get(TicketService.class)
        .getById(id)
        .map(item -> BEANS.get(TicketResponse.class).withItem(item))
        .orElseGet(TicketResponse::new);
  }

  @POST
  @Path("list")
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  public TicketResponse list(TicketRestrictionDo restrictions) {
    MaxResultsHelper.ResultLimiter limiter = BEANS.get(MaxResultsHelper.class).limiter(restrictions);
    List<TicketDo> tickets = BEANS.get(TicketService.class)
      .list(restrictions, limiter.getQueryLimit())
      .collect(Collectors.toList());
    TicketResponse response = BEANS.get(TicketResponse.class);
    return response.withItems(limiter.limit(tickets, response));
  }

  @PUT
  @Path("/{id}")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public TicketResponse store(@PathParam("id") String id, TicketDo ticket) {
    return BEANS.get(TicketResponse.class)
        .withItem(BEANS.get(TicketService.class).store(id, ticket));
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public TicketResponse create(TicketDo ticket) {
    return BEANS.get(TicketResponse.class)
        .withItem(BEANS.get(TicketService.class).create(ticket));
  }

  @DELETE
  @Path("/{id}")
  @Consumes(MediaType.APPLICATION_JSON)
  public void remove(@PathParam("id") String id) {
    BEANS.get(TicketService.class).remove(id);
  }
}
