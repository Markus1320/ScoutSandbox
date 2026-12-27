import CustomerFormModel, {CustomerFormWidgetMap} from './CustomerFormModel';
import {Form, FormModel, scout} from '@eclipse-scout/core';
import {CustomerDo, CustomerRestClient} from '../index';

export class CustomerForm extends Form {
  declare data: CustomerDo;
  declare widgetMap: CustomerFormWidgetMap;

  protected override _jsonModel(): FormModel {
    return CustomerFormModel();
  }

  override exportData(): CustomerDo {
    return scout.create(CustomerDo, {
      ...this.data,
      name: this.widget('NameField').value,
      email: this.widget('EmailField').value,
      city: this.widget('CityField').value
    });
  }

  override importData() {
    let customer = this.data;
    this.widget('NameField').setValue(customer.name);
    this.widget('EmailField').setValue(customer.email);
    this.widget('CityField').setValue(customer.city);
  }

  protected override _save(data: CustomerDo): JQuery.Promise<void> {
    let rest = scout.create(CustomerRestClient);
    return (data.id ? rest.store(data) : rest.create(data))
      .then(() => undefined);
  }

  protected override _load(): JQuery.Promise<CustomerDo> {
    if (this.data.id) {
      this.setTitle(this.session.text('EditCustomer'));
      // refresh data from server
      return scout.create(CustomerRestClient).load(this.data.id)
        .then(p => {
          this.setSubTitle(`${p.name}`);
          return p;
        });
    }
    this.setTitle(this.session.text('CreateCustomer'));
    return $.resolvedPromise(this.data);
  }
}


