package org.eclipse.scout.apps.helloscoutjs.data.customer;

import jakarta.annotation.Generated;
import org.eclipse.scout.rt.dataobject.DoEntity;
import org.eclipse.scout.rt.dataobject.DoList;
import org.eclipse.scout.rt.dataobject.TypeName;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

@TypeName("helloscoutjs.CustomerResponse")
public class CustomerResponse extends DoEntity {

  public DoList<CustomerDo> items() {
    return doList("items");
  }

  public CustomerResponse withItem(CustomerDo customer) {
    items().get().add(customer);
    return this;
  }

  public CustomerResponse withItems(Stream<CustomerDo> customers) {
    items().clear();
    List<CustomerDo> customerDos = items().get();
    customers.forEachOrdered(customerDos::add);
    return this;
  }

  /* **************************************************************************
   * GENERATED CONVENIENCE METHODS
   * *************************************************************************/

  @Generated("DoConvenienceMethodsGenerator")
  public CustomerResponse withItems(Collection<? extends CustomerDo> items) {
    items().updateAll(items);
    return this;
  }

  @Generated("DoConvenienceMethodsGenerator")
  public CustomerResponse withItems(CustomerDo... items) {
    items().updateAll(items);
    return this;
  }

  @Generated("DoConvenienceMethodsGenerator")
  public List<CustomerDo> getItems() {
    return items().get();
  }
}
