import {FormModel, GroupBox, ResetMenu, SearchMenu, StringField} from '@eclipse-scout/core';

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
            label: '${textKey:Name}'
          },
          {
            id: 'CustomerField',
            objectType: StringField,
            maxLength: 200,
            label: '${textKey:City}'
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
  'CustomerField': StringField;
  'SearchMenu': SearchMenu;
  'ResetMenu': ResetMenu;
};
