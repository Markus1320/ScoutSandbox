import CustomerSearchFormModel, {CustomerSearchFormWidgetMap} from './CustomerSearchFormModel';
import {Form, FormModel, scout} from '@eclipse-scout/core';
import {CustomerRestrictionDo} from '../index';

export class CustomerSearchForm extends Form {
  declare widgetMap: CustomerSearchFormWidgetMap;

  protected override _jsonModel(): FormModel {
    return CustomerSearchFormModel();
  }

  override exportData(): CustomerRestrictionDo {
    return scout.create(CustomerRestrictionDo, {
      name: this.widget('NameField').value,
      city: this.widget('CityField').value
    });
  }
}
