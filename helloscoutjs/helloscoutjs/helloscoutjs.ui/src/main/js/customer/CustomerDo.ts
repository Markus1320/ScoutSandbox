import {BaseDoEntity, typeName} from '@eclipse-scout/core';

@typeName('helloscoutjs.Customer')
export class CustomerDo extends BaseDoEntity {
  name: string;
  id: string;
  email: string;
  city: string;
}
