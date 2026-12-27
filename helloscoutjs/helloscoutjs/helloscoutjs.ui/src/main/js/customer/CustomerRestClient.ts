import {AbstractRestClient, CustomerDo, CustomerRestrictionDo} from '../index';
import {systems} from '@eclipse-scout/core';

export class CustomerRestClient extends AbstractRestClient {

  static DATA_TYPE = 'customer';

  constructor() {
    super(CustomerRestClient.DATA_TYPE, systems.getOrCreate().getEndpointUrl('customers') + '/');
  }

  /**
   * Loads a single customer.
   * @param id The id of the customer to fetch. Must not be null.
   */
  load(id: string): JQuery.Promise<CustomerDo> {
    return this._loadItem(id);
  }

  /**
   * Gets all customers matching the given restrictions.
   * @param restriction Filters which customers to fetch. Must not be null.
   * @returns The customers matching the restriction
   */
  list(restriction: CustomerRestrictionDo): JQuery.Promise<CustomerDo[]> {
    return this._listItems(restriction);
  }

  /**
   * Creates a new customer.
   * @param customer The customer to create. Must not be null.
   * @returns the created customer
   */
  create(customer: CustomerDo): JQuery.Promise<CustomerDo> {
    return this._createItem(customer);
  }

  /**
   * Updates an existing customer.
   * @param customer The customer to update. Must not be null.
   * @returns The updated customer
   */
  store(customer: CustomerDo): JQuery.Promise<CustomerDo> {
    return this._storeItem(customer.id, customer);
  }

  /**
   * Deletes a customer.
   * @param id The id of the customer to delete. Must not be null.
   */
  remove(id: string): JQuery.Promise<void> {
    return this._removeItem(id);
  }
}
