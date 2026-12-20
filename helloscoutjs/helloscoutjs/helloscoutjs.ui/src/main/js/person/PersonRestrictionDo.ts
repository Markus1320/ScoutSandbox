import {BaseDoEntity, typeName} from '@eclipse-scout/core';

@typeName('helloscoutjs.PersonRestriction')
export class PersonRestrictionDo extends BaseDoEntity {
  firstName: string;
  lastName: string;
}
