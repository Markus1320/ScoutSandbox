package org.eclipse.scout.apps.helloscoutjs.data.ticket;

import jakarta.annotation.Generated;
import org.eclipse.scout.rt.dataobject.DoEntity;
import org.eclipse.scout.rt.dataobject.DoList;
import org.eclipse.scout.rt.dataobject.TypeName;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

@TypeName("helloscoutjs.TicketResponse")
public class TicketResponse extends DoEntity {

  public DoList<TicketDo> items() {
    return doList("items");
  }

  public TicketResponse withItem(TicketDo ticket) {
    items().get().add(ticket);
    return this;
  }

  public TicketResponse withItems(Stream<TicketDo> tickets) {
    items().clear();
    List<TicketDo> ticketDos = items().get();
    tickets.forEachOrdered(ticketDos::add);
    return this;
  }

  /* **************************************************************************
   * GENERATED CONVENIENCE METHODS
   * *************************************************************************/

  @Generated("DoConvenienceMethodsGenerator")
  public TicketResponse withItems(Collection<? extends TicketDo> items) {
    items().updateAll(items);
    return this;
  }

  @Generated("DoConvenienceMethodsGenerator")
  public TicketResponse withItems(TicketDo... items) {
    items().updateAll(items);
    return this;
  }

  @Generated("DoConvenienceMethodsGenerator")
  public List<TicketDo> getItems() {
    return items().get();
  }
}
