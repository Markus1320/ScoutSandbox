import {CancelMenu, FormModel, GroupBox, OkMenu, SmartField, StringField} from '@eclipse-scout/core';
import {CustomerLookupCall, TicketStatusLookupCall, TicketPriorityLookupCall} from '../index';

export default (): FormModel => ({
  displayHint: 'view',
  rootGroupBox: {
    id: 'MainBox',
    objectType: GroupBox,
    fields: [
      {
        id: 'DetailBox',
        objectType: GroupBox,
        fields: [
          {
            id: 'TitleField',
            objectType: StringField,
            label: '${textKey:Title}',
            maxLength: 200,
            mandatory: true
          },
          {
            id: 'CustomerField',
            objectType: SmartField<string>,
            label: '${textKey:Customer}',
            lookupCall: CustomerLookupCall,
            mandatory: true
          },
          {
            id: 'StatusField',
            objectType: SmartField<string>,
            label: '${textKey:Status}',
            lookupCall: TicketStatusLookupCall,
            maxLength: 200
          },
          {
            id: 'PriorityField',
            objectType: SmartField<string>,
            label: '${textKey:Priority}',
            lookupCall: TicketPriorityLookupCall,
            maxLength: 200
          }
        ]
      }
    ],
    menus: [
      {
        id: 'OkMenu',
        objectType: OkMenu,
        tooltipText: '${textKey:OkMenuTooltip}'
      },
      {
        id: 'CancelMenu',
        objectType: CancelMenu,
        tooltipText: '${textKey:CancelMenuTooltip}'
      }
    ]
  }
});

/* **************************************************************************
* GENERATED WIDGET MAPS
* **************************************************************************/

export type TicketFormWidgetMap = {
  'MainBox': GroupBox;
  'DetailBox': GroupBox;
  'TitleField': StringField;
  'CustomerField': SmartField<string>;
  'StatusField': SmartField<string>;
  'PriorityField': SmartField<string>;
  'OkMenu': OkMenu;
  'CancelMenu': CancelMenu;
};
