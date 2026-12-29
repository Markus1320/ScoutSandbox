package org.eclipse.scout.apps.helloscoutjs.core.customer;

import org.eclipse.scout.apps.helloscoutjs.core.ticket.TicketService;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerDo;
import org.eclipse.scout.apps.helloscoutjs.data.customer.ICustomerRepository;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.ITicketRepository;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketDo;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketRestrictionDo;
import org.eclipse.scout.rt.platform.BEANS;
import org.eclipse.scout.rt.platform.exception.VetoException;
import org.eclipse.scout.rt.testing.platform.mock.BeanMock;
import org.eclipse.scout.rt.testing.platform.runner.PlatformTestRunner;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.*;

@RunWith(PlatformTestRunner.class)
public class CustomerServiceTest {

  @BeanMock
  private ICustomerRepository m_customerRepo;
  @BeanMock
  private ITicketRepository m_ticketRepo;

  @Test
  public void testMissingName() {
    CustomerDo customer = new CustomerDo().withName("");

    assertThrows(VetoException.class, () -> BEANS.get(CustomerService.class).create(customer));
    verify(m_customerRepo, never()).create(any());
  }

  @Test
  public void testRemovalWithTickets() {
    TicketDo ticket = new TicketDo().withTitle("Example Title");
    List<TicketDo> ticketDoList = List.of(ticket);
    TicketRestrictionDo ticketRestriction = new TicketRestrictionDo().withCustomerId("abc");

    when(m_ticketRepo.list(ticketRestriction, 1)).thenReturn(ticketDoList.stream());

    assertThrows(VetoException.class, () -> BEANS.get(CustomerService.class).remove("abc"));
    verify(m_customerRepo, never()).remove(any());
  }

  @Test
  public void testValidRemoval() {
    List<TicketDo> ticketDoList = List.of();
    TicketRestrictionDo ticketRestriction = new TicketRestrictionDo().withCustomerId("abc");

    when(m_ticketRepo.list(ticketRestriction, 1)).thenReturn(ticketDoList.stream());
    when(m_customerRepo.remove("abc")).thenReturn(1);

    BEANS.get(CustomerService.class).remove("abc");

    verify(m_customerRepo).remove(any());
  }
}
