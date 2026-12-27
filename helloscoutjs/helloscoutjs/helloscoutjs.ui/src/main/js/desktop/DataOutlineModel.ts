import {Outline, OutlineModel} from '@eclipse-scout/core';
import {CustomerTablePage, PersonTablePage} from '../index';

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
    }
  ]
});

export type DataOutlineWidgetMap = {
  'helloscoutjs.DataOutline': Outline;
};
