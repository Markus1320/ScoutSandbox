import {BaseDoEntity, typeName} from '@eclipse-scout/core';

@typeName('helloscoutjs.Ticket')
export class TicketDo extends BaseDoEntity {
  title: string;
  id: string;
  status: string;
  priority: string;
  customerId: string;
}
