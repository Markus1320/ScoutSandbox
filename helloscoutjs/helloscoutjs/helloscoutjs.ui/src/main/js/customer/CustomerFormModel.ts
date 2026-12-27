import {CancelMenu, CheckBoxField, FormModel, GroupBox, NumberField, OkMenu, StringField} from '@eclipse-scout/core';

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
            id: 'NameField',
            objectType: StringField,
            label: '${textKey:Name}',
            maxLength: 200,
            mandatory: true
          },
          {
            id: 'EmailField',
            objectType: StringField,
            label: '${textKey:Email}',
            maxLength: 200
          },
          {
            id: 'CityField',
            objectType: StringField,
            label: '${textKey:City}',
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

export type CustomerFormWidgetMap = {
  'MainBox': GroupBox;
  'DetailBox': GroupBox;
  'NameField': StringField;
  'IdField': StringField;
  'EmailField': StringField;
  'CityField': StringField;
  'OkMenu': OkMenu;
  'CancelMenu': CancelMenu;
};
