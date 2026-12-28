import {
  AggregateTableControl, Column, icons, Menu, PageWithTable, PageWithTableModel, SearchFormTableControl,
  SmartColumn, Table
} from '@eclipse-scout/core';
import {CustomerLookupCall, TicketPriorityLookupCall, TicketSearchForm, TicketStatusLookupCall} from '../index';
import {TicketSearchFormWidgetMap} from './TicketSearchFormModel';

export default (): PageWithTableModel => ({
  objectType: PageWithTable,
  leaf: true,
  text: '${textKey:Tickets}',
  detailTable: {
    objectType: Table,
    columns: [
      {
        id: 'TitleColumn',
        objectType: Column,
        text: '${textKey:Title}',
        width: 200
      },
      {
        id: 'CustomerColumn',
        objectType: SmartColumn<string>,
        text: '${textKey:Customer}',
        lookupCall: CustomerLookupCall,
        width: 200,
      },
      {
        id: 'StatusColumn',
        objectType: SmartColumn<string>,
        text: '${textKey:Status}',
        lookupCall: TicketStatusLookupCall,
        width: 200
      },
      {
        id: 'PriorityColumn',
        objectType: SmartColumn<string>,
        text: '${textKey:Priority}',
        lookupCall: TicketPriorityLookupCall,
        width: 200
      }
    ],
    menus: [
      {
        id: 'EditTicketMenu',
        objectType: Menu,
        text: '${textKey:EditTicket}',
        iconId: icons.PENCIL,
        menuTypes: [Table.MenuType.SingleSelection]
      },
      {
        id: 'CreateTicketMenu',
        objectType: Menu,
        text: '${textKey:CreateTicket}',
        iconId: icons.PLUS
      },
      {
        id: 'DeleteTicketMenu',
        objectType: Menu,
        text: '${textKey:DeleteTicket}',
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
          objectType: TicketSearchForm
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

export class TicketTablePageTable extends Table {
  declare widgetMap: TicketTablePageTableWidgetMap;
  declare columnMap: TicketTablePageTableColumnMap;
}

export type TicketTablePageTableWidgetMap = {
  'EditTicketMenu': Menu;
  'CreateTicketMenu': Menu;
  'DeleteTicketMenu': Menu;
  'SearchFormTableControl': SearchFormTableControl;
  'SearchForm': TicketSearchForm;
  'AggregateTableControl': AggregateTableControl;
} & TicketSearchFormWidgetMap;

export type TicketTablePageTableColumnMap = {
  'TitleColumn': Column;
  'CustomerColumn': SmartColumn<string>;
  'StatusColumn': SmartColumn<string>;
  'PriorityColumn': SmartColumn<string>;
};
