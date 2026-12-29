package org.eclipse.scout.apps.helloscoutjs.core.customer;

import org.eclipse.scout.apps.helloscoutjs.data.customer.ICustomerRepository;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerDo;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerRestrictionDo;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.ITicketRepository;
import org.eclipse.scout.apps.helloscoutjs.data.ticket.TicketRestrictionDo;
import org.eclipse.scout.rt.platform.BEANS;
import org.eclipse.scout.rt.platform.exception.VetoException;
import org.eclipse.scout.rt.platform.service.IService;

import java.util.Optional;
import java.util.stream.Stream;

import static org.eclipse.scout.rt.platform.util.Assertions.assertNotNull;
import static org.eclipse.scout.rt.platform.util.Assertions.assertTrue;
import static org.eclipse.scout.rt.platform.util.StringUtility.hasText;

public class CustomerService implements IService {

  public CustomerDo store(String id, CustomerDo customerDo) {
    //TODO add validation and business logic here
    BEANS.get(ICustomerRepository.class).store(id, assertCustomerDo(customerDo));
    return customerDo;
  }

  public Optional<CustomerDo> getById(String customerId) {
    //TODO add validation and business logic here
    return BEANS.get(ICustomerRepository.class).getById(customerId);
  }

  public CustomerDo create(CustomerDo customer) {
    //TODO add validation and business logic here
    return BEANS.get(ICustomerRepository.class).create(assertCustomerDo(customer));
  }

  public int remove(String id) {
    //TODO add validation and business logic here
    TicketRestrictionDo restriction = new TicketRestrictionDo().withCustomerId(id);
    long ticketCount = BEANS.get(ITicketRepository.class)
      .list(restriction, 1)
      .count();

    if(ticketCount > 0) {
      throw new VetoException("A customer with existing tickets can not be removed.");
    }

    return BEANS.get(ICustomerRepository.class).remove(id);
  }

  public Stream<CustomerDo> list(CustomerRestrictionDo restrictions, int numberOfRows) {
    //TODO add validation and business logic here
    return BEANS.get(ICustomerRepository.class).list(restrictions, numberOfRows);
  }

  protected CustomerDo assertCustomerDo(CustomerDo customer) {
    String name = customer.getName();
    if(name == null || name.isBlank()) {
      throw new VetoException("Please enter a name.");
    }
    assertTrue(hasText(assertNotNull(customer).getName()));
    return customer;
  }
}
