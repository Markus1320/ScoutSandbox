import TicketSearchFormModel, {TicketSearchFormWidgetMap} from './TicketSearchFormModel';
import {Form, FormModel, scout} from '@eclipse-scout/core';
import {TicketRestrictionDo} from '../index';

export class TicketSearchForm extends Form {
  declare widgetMap: TicketSearchFormWidgetMap;

  protected override _jsonModel(): FormModel {
    return TicketSearchFormModel();
  }

  override exportData(): TicketRestrictionDo {
    return scout.create(TicketRestrictionDo, {
      title: this.widget('TitleField').value,
      customerId: this.widget('CustomerField').value
    });
  }
}
