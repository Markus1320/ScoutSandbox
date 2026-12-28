package org.eclipse.scout.apps.helloscoutjs.core.ticket;

import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketDo;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketRestrictionDo;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.ITicketRepository;
import org.eclipse.scout.rt.platform.BEANS;
import org.eclipse.scout.rt.platform.service.IService;

import java.util.Optional;
import java.util.stream.Stream;

import static org.eclipse.scout.rt.platform.util.Assertions.assertNotNull;
import static org.eclipse.scout.rt.platform.util.Assertions.assertTrue;
import static org.eclipse.scout.rt.platform.util.StringUtility.hasText;

public class TicketService implements IService {

  public TicketDo store(String id, TicketDo ticketDo) {
    //TODO add validation and business logic here
    BEANS.get(ITicketRepository.class).store(id, assertTicketDo(ticketDo));
    return ticketDo;
  }

  public Optional<TicketDo> getById(String ticketId) {
    //TODO add validation and business logic here
    return BEANS.get(ITicketRepository.class).getById(ticketId);
  }

  public TicketDo create(TicketDo ticket) {
    //TODO add validation and business logic here
    return BEANS.get(ITicketRepository.class).create(assertTicketDo(ticket));
  }

  public int remove(String id) {
    //TODO add validation and business logic here
    return BEANS.get(ITicketRepository.class).remove(id);
  }

  public Stream<TicketDo> list(TicketRestrictionDo restrictions, int numberOfRows) {
    //TODO add validation and business logic here
    return BEANS.get(ITicketRepository.class).list(restrictions, numberOfRows);
  }

  protected TicketDo assertTicketDo(TicketDo ticket) {
    assertTrue(hasText(assertNotNull(ticket).getTitle()));
    assertTrue(hasText(assertNotNull(ticket).getCustomerId()));
    return ticket;
  }
}
