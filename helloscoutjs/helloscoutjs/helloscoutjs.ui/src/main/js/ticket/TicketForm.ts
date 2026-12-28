import TicketFormModel, {TicketFormWidgetMap} from './TicketFormModel';
import {Form, FormModel, scout} from '@eclipse-scout/core';
import {TicketDo, TicketRestClient} from '../index';

export class TicketForm extends Form {
  declare data: TicketDo;
  declare widgetMap: TicketFormWidgetMap;

  protected override _jsonModel(): FormModel {
    return TicketFormModel();
  }

  override exportData(): TicketDo {
    return scout.create(TicketDo, {
      ...this.data,
      title: this.widget('TitleField').value,
      customerId: this.widget('CustomerField').value,
      status: this.widget('StatusField').value,
      priority: this.widget('PriorityField').value
    });
  }

  override importData() {
    let ticket = this.data;
    this.widget('TitleField').setValue(ticket.title);
    this.widget('CustomerField').setValue(ticket.customerId);
    this.widget('StatusField').setValue(ticket.status);
    this.widget('PriorityField').setValue(ticket.priority);
  }

  protected override _save(data: TicketDo): JQuery.Promise<void> {
    let rest = scout.create(TicketRestClient);
    return (data.id ? rest.store(data) : rest.create(data))
      .then(() => undefined);
  }

  protected override _load(): JQuery.Promise<TicketDo> {
    if (this.data.id) {
      this.setTitle(this.session.text('EditTicket'));
      // refresh data from server
      return scout.create(TicketRestClient).load(this.data.id)
        .then(t => {
          this.setSubTitle(`${t.title}`);
          return t;
        });
    }
    this.setTitle(this.session.text('CreateTicket'));
    return $.resolvedPromise(this.data);
  }
}


