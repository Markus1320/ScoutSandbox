import {Outline, OutlineModel} from '@eclipse-scout/core';
import {CustomerTablePage, TicketTablePage} from '../index';

export default (): OutlineModel => ({
  id: 'helloscoutjs.DataOutline',
  title: '${textKey:MyDataOutlineTitle}',
  objectType: Outline,
  nodes: [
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
