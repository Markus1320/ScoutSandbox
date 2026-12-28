package org.eclipse.scout.apps.helloscoutjs.persistence.ticket;

import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketDo;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketRestrictionDo;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.ITicketRepository;
import org.eclipse.scout.apps.helloscoutjs.persistence.common.AbstractRepository;
import org.eclipse.scout.apps.helloscoutjs.persistence.common.DoEntityBeanMappings;
import org.eclipse.scout.apps.helloscoutjs.persistence.tables.Ticket;
import org.eclipse.scout.apps.helloscoutjs.persistence.tables.records.TicketRecord;
import org.eclipse.scout.rt.platform.BEANS;
import org.eclipse.scout.rt.platform.util.StringUtility;
import org.jooq.Condition;
import org.jooq.Field;

import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

import static org.eclipse.scout.apps.helloscoutjs.persistence.JooqSqlService.jooq;
import static org.jooq.impl.DSL.noCondition;

public class TicketRepository extends AbstractRepository<Ticket, TicketRecord, TicketDo> implements ITicketRepository {

  @Override
  public Ticket getTable() {
    return Ticket.TICKET;
  }

  @Override
  public Field<String> getIdColumn() {
    return Ticket.TICKET.TICKET_ID;
  }

  @Override
  public void store(String id, TicketDo ticket) {
    super.store(id, doToRec(ticket));
  }

  @Override
  public Stream<TicketDo> list(TicketRestrictionDo restrictions, int numberOfRows) {
    Ticket ticketTab = Ticket.TICKET.as("t");
    Condition nameRestriction = StringUtility.hasText(restrictions.getTitle())
      ? ticketTab.TITLE.likeIgnoreCase('%' + restrictions.getTitle() + '%')
      : noCondition();
    Condition customerRestriction = StringUtility.hasText(restrictions.getCustomerId())
      ? ticketTab.CUSTOMER_ID.eq(restrictions.getCustomerId())
      : noCondition();
    return jooq()
      .select()
      .from(ticketTab)
      .where(nameRestriction, customerRestriction)
      .limit(numberOfRows)
      .fetchStream()
      .map(r -> r.into(ticketTab))
      .map(this::recToDo);
  }

  @Override
  public Optional<TicketDo> getById(String ticketId) {
    return get(ticketId).map(this::recToDo);
  }

  @Override
  public TicketDo create(TicketDo ticket) {
    TicketRecord newTicketRecord = newRecord();
    String newTicketId = UUID.randomUUID().toString();

    fromDoToRecord(ticket, newTicketRecord)
      .setTicketId(newTicketId);
    newTicketRecord.store();
    return fromRecordToDo(newTicketRecord, ticket);
  }

  protected TicketDo recToDo(TicketRecord ticketRecord) {
    return fromRecordToDo(ticketRecord, BEANS.get(TicketDo.class));
  }

  protected TicketRecord doToRec(TicketDo ticket) {
    return fromDoToRecord(ticket, new TicketRecord());
  }

  @Override
  protected DoEntityBeanMappings<TicketDo, TicketRecord> mappings() {
    return new DoEntityBeanMappings<TicketDo, TicketRecord>().with(TicketDo::id, TicketRecord::getTicketId)
      .with(TicketDo::title, TicketRecord::getTitle, TicketRecord::setTitle)
      .with(TicketDo::status, TicketRecord::getStatus, TicketRecord::setStatus)
      .with(TicketDo::priority, TicketRecord::getPriority, TicketRecord::setPriority)
      .with(TicketDo::customerId, TicketRecord::getCustomerId, TicketRecord::setCustomerId);
  }
}
