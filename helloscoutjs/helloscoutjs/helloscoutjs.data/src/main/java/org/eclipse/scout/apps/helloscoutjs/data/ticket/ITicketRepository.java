package org.eclipse.scout.apps.helloscoutjs.data.ticket;

import org.eclipse.scout.rt.platform.ApplicationScoped;

import java.util.Optional;
import java.util.stream.Stream;

@ApplicationScoped
public interface ITicketRepository {

  void store(String id, TicketDo ticket);

  Stream<TicketDo> list(TicketRestrictionDo restrictions, int numberOfRows);

  Optional<TicketDo> getById(String id);

  int remove(String id);

  TicketDo create(TicketDo ticket);
}
