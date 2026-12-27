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
            id: 'NameField',
            objectType: StringField,
            maxLength: 200,
            label: '${textKey:Name}'
          },
          {
            id: 'CityField',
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

export type CustomerSearchFormWidgetMap = {
  'MainBox': GroupBox;
  'DetailBox': GroupBox;
  'NameField': StringField;
  'CityField': StringField;
  'SearchMenu': SearchMenu;
  'ResetMenu': ResetMenu;
};
