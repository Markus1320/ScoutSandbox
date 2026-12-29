import {scout} from '@eclipse-scout/core';
import {CustomerDo, CustomerForm} from '../../../main/js';

describe('CustomerForm', () => {
  let session: SandboxSession;

  beforeEach(() => {
    setFixtures(sandbox());
    session = sandboxSession({
      desktop: {
        // Bench is not visible by default for sandbox sessions.
        // It is required here because forms with display style view are opened
        benchVisible: true
      }
    });
  });

  describe('open with customer', () => {
    it('keeps the id when exporting', () => {
      let customerForm = scout.create(CustomerForm, {parent: session.desktop});
      customerForm.setData(scout.create(CustomerDo, {id: 'abc', name: 'Example Company'}));
      customerForm.importData();

      customerForm.widget('NameField').setValue('New Name');

      let result = customerForm.exportData();

      expect(result.id).toBe('abc');
      expect(result.name).toBe('New Name');
    })
  });
});
