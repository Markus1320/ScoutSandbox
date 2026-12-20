import {Outline, OutlineModel} from '@eclipse-scout/core';
import {PersonTablePage} from '../index';

export default (): OutlineModel => ({
  id: 'helloscoutjs.DataOutline',
  title: '${textKey:MyDataOutlineTitle}',
  objectType: Outline,
  nodes: [
    {
      objectType: PersonTablePage
    }
  ]
});

export type DataOutlineWidgetMap = {
  'helloscoutjs.DataOutline': Outline;
};
