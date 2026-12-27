import {AggregateTableControl, Column, icons, Menu,  PageWithTable, PageWithTableModel, SearchFormTableControl, Table} from '@eclipse-scout/core';
import {CustomerSearchForm} from '../index';
import {CustomerSearchFormWidgetMap} from './CustomerSearchFormModel';

export default (): PageWithTableModel => ({
  objectType: PageWithTable,
  leaf: true,
  text: '${textKey:Customers}',
  detailTable: {
    objectType: Table,
    columns: [
      {
        id: 'NameColumn',
        objectType: Column,
        text: '${textKey:Name}',
        width: 200
      },
      {
        id: 'EmailColumn',
        objectType: Column,
        text: '${textKey:Email}',
        width: 200
      },
      {
        id: 'CityColumn',
        objectType: Column,
        text: '${textKey:City}',
        width: 200
      },
      {
        id: 'Id',
        objectType: Column,
        displayable: false,
      }
    ],
    menus: [
      {
        id: 'EditCustomerMenu',
        objectType: Menu,
        text: '${textKey:EditCustomer}',
        iconId: icons.PENCIL,
        menuTypes: [Table.MenuType.SingleSelection]
      },
      {
        id: 'CreateCustomerMenu',
        objectType: Menu,
        text: '${textKey:CreateCustomer}',
        iconId: icons.PLUS
      },
      {
        id: 'DeleteCustomerMenu',
        objectType: Menu,
        text: '${textKey:DeleteCustomer}',
        iconId: icons.REMOVE,
        menuTypes: [
          Table.MenuType.SingleSelection
        ]
      }
    ],
    tableControls: [
      {
        id: 'SearchFormTableControl',
        objectType: SearchFormTableControl,
        form: {
          id: 'SearchForm',
          objectType: CustomerSearchForm
        }
      },
      {
        id: 'AggregateTableControl',
        objectType: AggregateTableControl
      }
    ]
  }
});

/* **************************************************************************
* GENERATED WIDGET MAPS
* **************************************************************************/

export class CustomerTablePageTable extends Table {
  declare widgetMap: CustomerTablePageTableWidgetMap;
  declare columnMap: CustomerTablePageTableColumnMap;
}

export type CustomerTablePageTableWidgetMap = {
  'EditCustomerMenu': Menu;
  'CreateCustomerMenu': Menu;
  'DeleteCustomerMenu': Menu;
  'SearchFormTableControl': SearchFormTableControl;
  'SearchForm': CustomerSearchForm;
  'AggregateTableControl': AggregateTableControl;
} & CustomerSearchFormWidgetMap;

export type CustomerTablePageTableColumnMap = {
  'NameColumn': Column;
  'EmailColumn': Column;
  'CityColumn': Column;
};
