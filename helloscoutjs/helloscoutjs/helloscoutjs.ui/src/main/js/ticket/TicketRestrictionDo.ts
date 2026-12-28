import {BaseDoEntity, typeName} from '@eclipse-scout/core';

@typeName('helloscoutjs.TicketRestriction')
export class TicketRestrictionDo extends BaseDoEntity {
  title: string;
  customerId: string;
}
