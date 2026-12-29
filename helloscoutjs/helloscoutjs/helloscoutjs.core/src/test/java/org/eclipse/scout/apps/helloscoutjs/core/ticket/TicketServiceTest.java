package org.eclipse.scout.apps.helloscoutjs.core.ticket;

import org.eclipse.scout.apps.helloscoutjs.core.customer.CustomerService;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerDo;
import org.eclipse.scout.apps.helloscoutjs.data.customer.ICustomerRepository;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.ITicketRepository;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketDo;
import org.eclipse.scout.rt.platform.BEANS;
import org.eclipse.scout.rt.platform.exception.VetoException;
import org.eclipse.scout.rt.testing.platform.mock.BeanMock;
import org.eclipse.scout.rt.testing.platform.runner.PlatformTestRunner;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.Optional;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.*;

@RunWith(PlatformTestRunner.class)
public class TicketServiceTest {

  @BeanMock
  private ICustomerRepository m_customerRepo;
  @BeanMock
  private ITicketRepository m_ticketRepo;

  @Test
  public void testUnknownCustomer() {
    when(m_customerRepo.getById("abc")).thenReturn(Optional.empty());
    TicketDo ticket = new TicketDo().withTitle("Example Title").withCustomerId("abc");

    assertThrows(VetoException.class, () -> BEANS.get(TicketService.class).create(ticket));
    verify(m_ticketRepo, never()).create(any());
  }

  @Test
  public void testMissingTitle() {
    CustomerDo customer = new CustomerDo();
    when(m_customerRepo.getById("abc")).thenReturn(Optional.of(customer));
    TicketDo ticket = new TicketDo().withTitle("").withCustomerId("abc");

    assertThrows(VetoException.class, () -> BEANS.get(TicketService.class).create(ticket));
    verify(m_ticketRepo, never()).create(any());
  }

  @Test
  public void testValidTicket() {
    CustomerDo customer = new CustomerDo().withName("Example Company");
    when(m_customerRepo.getById("abc")).thenReturn(Optional.of(customer));
    TicketDo ticket = new TicketDo().withTitle("Example Title").withCustomerId("abc");

    BEANS.get(TicketService.class).create(ticket);

    verify(m_ticketRepo).create(ticket);
  }
}
