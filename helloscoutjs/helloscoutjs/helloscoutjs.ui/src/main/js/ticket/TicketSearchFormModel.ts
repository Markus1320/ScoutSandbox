import {FormModel, GroupBox, ResetMenu, SearchMenu, SmartField, StringField} from '@eclipse-scout/core';
import {CustomerLookupCall} from '../index';

export default (): FormModel => ({
  rootGroupBox: {
    id: 'MainBox',
    objectType: GroupBox,
    fields: [
      {
        id: 'DetailBox',
        objectType: GroupBox,
        gridColumnCount: 2,
        fields: [
          {
            id: 'TitleField',
            objectType: StringField,
            maxLength: 200,
            label: '${textKey:Title}'
          },
          {
            id: 'CustomerField',
            objectType: SmartField<string>,
            maxLength: 200,
            lookupCall: CustomerLookupCall,
            label: '${textKey:Customer}'
          }
        ]
      }
    ],
    menus: [
      {
        id: 'SearchMenu',
        objectType: SearchMenu
      },
      {
        id: 'ResetMenu',
        objectType: ResetMenu
      }
    ]
  }
});

/* **************************************************************************
* GENERATED WIDGET MAPS
* **************************************************************************/

export type TicketSearchFormWidgetMap = {
  'MainBox': GroupBox;
  'DetailBox': GroupBox;
  'TitleField': StringField;
  'CustomerField': SmartField<string>;
  'SearchMenu': SearchMenu;
  'ResetMenu': ResetMenu;
};
