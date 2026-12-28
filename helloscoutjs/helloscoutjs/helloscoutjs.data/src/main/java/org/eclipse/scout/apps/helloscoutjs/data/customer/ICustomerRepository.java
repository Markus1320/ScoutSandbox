package org.eclipse.scout.apps.helloscoutjs.data.customer;

import org.eclipse.scout.rt.platform.ApplicationScoped;

import java.util.Optional;
import java.util.stream.Stream;

@ApplicationScoped
public interface ICustomerRepository {

  void store(String id, CustomerDo customer);

  Stream<CustomerDo> list(CustomerRestrictionDo restrictions, int numberOfRows);

  Optional<CustomerDo> getById(String id);

  int remove(String id);

  CustomerDo create(CustomerDo customer);
}
