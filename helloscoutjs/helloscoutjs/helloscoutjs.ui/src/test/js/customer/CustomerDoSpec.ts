import {scout} from '@eclipse-scout/core';
import {CustomerDo} from '../../../main/js';

describe('CustomerDo', () => {
  it('initializes correctly from model', () => {
    let values = ['id', 'name', 'email', 'city'];
    let customer = scout.create(CustomerDo, {
      id: values[0],
      name: values[1],
      email: values[2],
      city: values[3],
    });

    expect(customer.id).toBe(values[0]);
    expect(customer.name).toBe(values[1]);
    expect(customer.email).toBe(values[2]);
    expect(customer.city).toBe(values[3]);
  });
});
