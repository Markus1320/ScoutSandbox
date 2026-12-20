import {typeName} from '@eclipse-scout/core';
import {AbstractItemResponse, PersonDo} from '../index';

@typeName('helloscoutjs.PersonResponse')
export class PersonResponse extends AbstractItemResponse<PersonDo> {
}
