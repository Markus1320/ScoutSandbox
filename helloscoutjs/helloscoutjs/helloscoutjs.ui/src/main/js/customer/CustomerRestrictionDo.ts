import {BaseDoEntity, typeName} from '@eclipse-scout/core';

@typeName('helloscoutjs.CustomerRestriction')
export class CustomerRestrictionDo extends BaseDoEntity {
  name: string;
  city: string;
  ids: string[];
}
