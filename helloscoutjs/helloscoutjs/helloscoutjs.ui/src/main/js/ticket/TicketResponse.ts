import {typeName} from '@eclipse-scout/core';
import {AbstractItemResponse, TicketDo} from '../index';

@typeName('helloscoutjs.TicketResponse')
export class TicketResponse extends AbstractItemResponse<TicketDo> {
}
