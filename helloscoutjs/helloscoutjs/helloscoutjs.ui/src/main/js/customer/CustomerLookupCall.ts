import {LookupCall, LookupResult, LookupRow, scout} from '@eclipse-scout/core';
import {CustomerDo, CustomerRestClient, CustomerRestrictionDo} from '../index';

export class CustomerLookupCall extends LookupCall<string> {

  constructor() {
    super();
    this.batch = true;
  }

  protected override _getByKeys(keys: string[]): JQuery.Promise<LookupResult<string>> {
    return this._search(scout.create(CustomerRestrictionDo, {ids: keys}))
  }

  protected override _getAll(): JQuery.Promise<LookupResult<string>> {
    return this._search(scout.create(CustomerRestrictionDo));
  }

  protected override _getByText(text: string): JQuery.Promise<LookupResult<string>> {
    return this._search(scout.create(CustomerRestrictionDo, {name: text}));
  }

  protected override _getByKey(key: string): JQuery.Promise<LookupResult<string>> {
    return scout.create(CustomerRestClient).load(key)
      .then(customer => this._createLookupResult([this._toLookupRow(customer)]));
  }

  protected _search(restriction: CustomerRestrictionDo): JQuery.Promise<LookupResult<string>> {
    return scout.create(CustomerRestClient).list(restriction)
      .then(customers => this._createLookupResult(customers.map(c => this._toLookupRow(c))));
  }

  protected _toLookupRow(customer: CustomerDo): LookupRow<string> {
    return scout.create(LookupRow<string>, {key: customer.id, text: customer.name});
  }
}
