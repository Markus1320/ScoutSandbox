import {EventHandler, InitModelOf, MessageBox, MessageBoxes, ObjectOrModel, PageWithTable, PageWithTableModel, scout, Table, TableRow} from '@eclipse-scout/core';
import {
  CustomerRestClient,
  DataChangeEvent,
  TicketDo,
  TicketForm,
  TicketRestClient,
  TicketRestrictionDo
} from '../index';
import TicketTablePageModel, {TicketTablePageTable} from './TicketTablePageModel';

export class TicketTablePage extends PageWithTable {
  declare detailTable: TicketTablePageTable;
  protected _dataChangeListener: EventHandler<DataChangeEvent>;

  protected override _jsonModel(): PageWithTableModel {
    return TicketTablePageModel();
  }

  protected override _init(model: InitModelOf<this>) {
    super._init(model);

    this._dataChangeListener = this._onDataChange.bind(this);
    this.session.desktop.on('dataChange', this._dataChangeListener);
  }

  protected override _initDetailTable(table: Table) {
    super._initDetailTable(table);

    let editTicketMenu = this.detailTable.widget('EditTicketMenu');
    editTicketMenu.on('action', this._onEditTicketMenuAction.bind(this));

    let deleteTicketMenu = this.detailTable.widget('DeleteTicketMenu');
    deleteTicketMenu.on('action', this._onDeleteTicketMenuAction.bind(this));

    let createTicketMenu = this.detailTable.widget('CreateTicketMenu');
    createTicketMenu.on('action', this._onCreateTicketMenuAction.bind(this));
  }

  protected override _destroy() {
    this.session.desktop.off('dataChange', this._dataChangeListener);
    super._destroy();
  }

  protected _onDataChange(event: DataChangeEvent) {
    if (event.dataType === TicketRestClient.DATA_TYPE || event.dataType === CustomerRestClient.DATA_TYPE) {
      this.reloadPage();
    }
  }

  protected override _loadTableData(restriction: TicketRestrictionDo): JQuery.Promise<TicketDo[]> {
    return scout.create(TicketRestClient).list(this._withMaxRowCountContribution(restriction));
  }

  protected override _transformTableDataToTableRows(tableData: TicketDo[]): ObjectOrModel<TableRowWithTicket>[] {
    return tableData.map(ticket => {
      return {
        ticket: ticket,
        cells: [
          ticket.title,
          ticket.customerId,
          ticket.status,
          ticket.priority
        ]
      };
    });
  }

  protected _getSelectedTicket(): TicketDo {
    let selection = this.detailTable.selectedRow() as TableRowWithTicket;
    return selection?.ticket;
  }

  protected _createTicketForm(): TicketForm {
    let outline = this.outline;
    return scout.create(TicketForm, {
      parent: outline
    });
  }

  protected _onEditTicketMenuAction() {
    let ticketForm = this._createTicketForm();
    ticketForm.setData(this._getSelectedTicket());
    ticketForm.open();
  }

  protected _onDeleteTicketMenuAction() {
    MessageBoxes.openYesNo(this.session.desktop, this.session.text('DeleteConfirmationTextNoItemList'))
      .then(button => {
        if (button === MessageBox.Buttons.YES) {
          scout.create(TicketRestClient).remove(this._getSelectedTicket().id);
        }
      });
  }

  protected _onCreateTicketMenuAction() {
    let ticketForm = this._createTicketForm();
    let emptyTicket = scout.create(TicketDo, {status: 'open'});
    ticketForm.setData(emptyTicket);
    ticketForm.open();
  }
}

export interface TableRowWithTicket extends TableRow {
  ticket: TicketDo;
}
