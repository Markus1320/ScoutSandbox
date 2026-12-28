package org.eclipse.scout.apps.helloscoutjs.persistence.customer;

import org.eclipse.scout.apps.helloscoutjs.data.customer.ICustomerRepository;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerDo;
import org.eclipse.scout.apps.helloscoutjs.data.customer.CustomerRestrictionDo;
import org.eclipse.scout.apps.helloscoutjs.persistence.common.AbstractRepository;
import org.eclipse.scout.apps.helloscoutjs.persistence.common.DoEntityBeanMappings;
import org.eclipse.scout.apps.helloscoutjs.persistence.tables.Customer;
import org.eclipse.scout.apps.helloscoutjs.persistence.tables.records.CustomerRecord;
import org.eclipse.scout.rt.platform.BEANS;
import org.eclipse.scout.rt.platform.util.StringUtility;
import org.jooq.Condition;
import org.jooq.Field;

import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

import static org.eclipse.scout.apps.helloscoutjs.persistence.JooqSqlService.jooq;
import static org.jooq.impl.DSL.noCondition;

public class CustomerRepository extends AbstractRepository<Customer, CustomerRecord, CustomerDo> implements ICustomerRepository {

  @Override
  public Customer getTable() {
    return Customer.CUSTOMER;
  }

  @Override
  public Field<String> getIdColumn() {
    return Customer.CUSTOMER.CUSTOMER_ID;
  }

  @Override
  public void store(String id, CustomerDo customer) {
    super.store(id, doToRec(customer));
  }

  @Override
  public Stream<CustomerDo> list(CustomerRestrictionDo restrictions, int numberOfRows) {
    Customer customerTab = Customer.CUSTOMER.as("c");
    Condition nameRestriction = StringUtility.hasText(restrictions.getName())
      ? customerTab.NAME.likeIgnoreCase('%' + restrictions.getName() + '%')
      : noCondition();
    Condition cityRestriction = StringUtility.hasText(restrictions.getCity())
      ? customerTab.CITY.likeIgnoreCase('%' + restrictions.getCity() + '%')
      : noCondition();
    Condition idRestriction = restrictions.getIds().isEmpty()
      ? noCondition()
      : customerTab.CUSTOMER_ID.in(restrictions.getIds());
    return jooq()
      .select()
      .from(customerTab)
      .where(nameRestriction, cityRestriction, idRestriction)
      .limit(numberOfRows)
      .fetchStream()
      .map(r -> r.into(customerTab))
      .map(this::recToDo);
  }

  @Override
  public Optional<CustomerDo> getById(String customerId) {
    return get(customerId).map(this::recToDo);
  }

  @Override
  public CustomerDo create(CustomerDo customer) {
    CustomerRecord newCustomerRecord = newRecord();
    String newCustomerId = UUID.randomUUID().toString();

    fromDoToRecord(customer, newCustomerRecord)
      .setCustomerId(newCustomerId);
    newCustomerRecord.store();
    return fromRecordToDo(newCustomerRecord, customer);
  }

  protected CustomerDo recToDo(CustomerRecord customerRecord) {
    return fromRecordToDo(customerRecord, BEANS.get(CustomerDo.class));
  }

  protected CustomerRecord doToRec(CustomerDo customer) {
    return fromDoToRecord(customer, new CustomerRecord());
  }

  @Override
  protected DoEntityBeanMappings<CustomerDo, CustomerRecord> mappings() {
    return new DoEntityBeanMappings<CustomerDo, CustomerRecord>().with(CustomerDo::id, CustomerRecord::getCustomerId)
      .with(CustomerDo::name, CustomerRecord::getName, CustomerRecord::setName)
      .with(CustomerDo::email, CustomerRecord::getEmail, CustomerRecord::setEmail)
      .with(CustomerDo::city, CustomerRecord::getCity, CustomerRecord::setCity);
  }
}
