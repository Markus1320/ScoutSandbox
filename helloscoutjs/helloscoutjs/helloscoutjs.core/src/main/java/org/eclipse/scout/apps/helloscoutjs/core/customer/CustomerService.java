package org.eclipse.scout.apps.helloscoutjs.core.customer;

import org.eclipse.scout.apps.helloscoutjs.data.customer.ICustomerRepository;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerDo;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerRestrictionDo;
import org.eclipse.scout.rt.platform.BEANS;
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
    return BEANS.get(ICustomerRepository.class).remove(id);
  }

  public Stream<CustomerDo> list(CustomerRestrictionDo restrictions, int numberOfRows) {
    //TODO add validation and business logic here
    return BEANS.get(ICustomerRepository.class).list(restrictions, numberOfRows);
  }

  protected CustomerDo assertCustomerDo(CustomerDo customer) {
    assertTrue(hasText(assertNotNull(customer).getName()));
    return customer;
  }
}
