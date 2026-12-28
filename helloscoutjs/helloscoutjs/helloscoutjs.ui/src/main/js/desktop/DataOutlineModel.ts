import {Outline, OutlineModel} from '@eclipse-scout/core';
import {CustomerTablePage, TicketTablePage, PersonTablePage} from '../index';

export default (): OutlineModel => ({
  id: 'helloscoutjs.DataOutline',
  title: '${textKey:MyDataOutlineTitle}',
  objectType: Outline,
  nodes: [
    {
      objectType: PersonTablePage
    },
    {
      objectType: CustomerTablePage
    },
    {
      objectType: TicketTablePage
    }
  ]
});

export type DataOutlineWidgetMap = {
  'helloscoutjs.DataOutline': Outline;
};
