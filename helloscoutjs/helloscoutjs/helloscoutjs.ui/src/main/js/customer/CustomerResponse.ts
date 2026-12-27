import {typeName} from '@eclipse-scout/core';
import {AbstractItemResponse, CustomerDo} from '../index';

@typeName('helloscoutjs.CustomerResponse')
export class CustomerResponse extends AbstractItemResponse<CustomerDo> {
}
