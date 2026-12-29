import {EventHandler, InitModelOf, MessageBox, MessageBoxes, ObjectOrModel, PageWithTable, PageWithTableModel, scout, Table, TableRow, App} from '@eclipse-scout/core';
import {DataChangeEvent, CustomerDo, CustomerForm, CustomerRestClient, CustomerRestrictionDo} from '../index';
import CustomerTablePageModel, {CustomerTablePageTable} from './CustomerTablePageModel';

export class CustomerTablePage extends PageWithTable {
  declare detailTable: CustomerTablePageTable;
  protected _dataChangeListener: EventHandler<DataChangeEvent>;

  protected override _jsonModel(): PageWithTableModel {
    return CustomerTablePageModel();
  }

  protected override _init(model: InitModelOf<this>) {
    super._init(model);

    this._dataChangeListener = this._onDataChange.bind(this);
    this.session.desktop.on('dataChange', this._dataChangeListener);
  }

  protected override _initDetailTable(table: Table) {
    super._initDetailTable(table);

    let editCustomerMenu = this.detailTable.widget('EditCustomerMenu');
    editCustomerMenu.on('action', this._onEditCustomerMenuAction.bind(this));

    let deleteCustomerMenu = this.detailTable.widget('DeleteCustomerMenu');
    deleteCustomerMenu.on('action', this._onDeleteCustomerMenuAction.bind(this));

    let createCustomerMenu = this.detailTable.widget('CreateCustomerMenu');
    createCustomerMenu.on('action', this._onCreateCustomerMenuAction.bind(this));
  }

  protected override _destroy() {
    this.session.desktop.off('dataChange', this._dataChangeListener);
    super._destroy();
  }

  protected _onDataChange(event: DataChangeEvent) {
    if (event.dataType === CustomerRestClient.DATA_TYPE) {
      this.reloadPage();
    }
  }

  protected override _loadTableData(restriction: CustomerRestrictionDo): JQuery.Promise<CustomerDo[]> {
    return scout.create(CustomerRestClient).list(this._withMaxRowCountContribution(restriction));
  }

  protected override _transformTableDataToTableRows(tableData: CustomerDo[]): ObjectOrModel<TableRowWithCustomer>[] {
    return tableData.map(customer => {
      return {
        customer: customer,
        cells: [
          customer.name,
          customer.email,
          customer.city
        ]
      };
    });
  }

  protected _getSelectedCustomer(): CustomerDo {
    let selection = this.detailTable.selectedRow() as TableRowWithCustomer;
    return selection?.customer;
  }

  protected _createCustomerForm(): CustomerForm {
    let outline = this.outline;
    return scout.create(CustomerForm, {
      parent: outline
    });
  }

  protected _onEditCustomerMenuAction() {
    let customerForm = this._createCustomerForm();
    customerForm.setData(this._getSelectedCustomer());
    customerForm.open();
  }

  protected _onDeleteCustomerMenuAction() {
    MessageBoxes.openYesNo(this.session.desktop, this.session.text('DeleteConfirmationTextNoItemList'))
      .then(button => {
        if (button === MessageBox.Buttons.YES) {
          scout.create(CustomerRestClient).remove(this._getSelectedCustomer().id).catch(error => App.get().errorHandler.handle(error));
        }
      });
  }

  protected _onCreateCustomerMenuAction() {
    let customerForm = this._createCustomerForm();
    let emptyCustomer = scout.create(CustomerDo);
    customerForm.setData(emptyCustomer);
    customerForm.open();
  }
}

export interface TableRowWithCustomer extends TableRow {
  customer: CustomerDo;
}
