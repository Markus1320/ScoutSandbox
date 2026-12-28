import {AbstractRestClient, TicketDo, TicketRestrictionDo} from '../index';
import {systems} from '@eclipse-scout/core';

export class TicketRestClient extends AbstractRestClient {

  static DATA_TYPE = 'ticket';

  constructor() {
    super(TicketRestClient.DATA_TYPE, systems.getOrCreate().getEndpointUrl('tickets') + '/');
  }

  /**
   * Loads a single ticket.
   * @param id The id of the ticket to fetch. Must not be null.
   */
  load(id: string): JQuery.Promise<TicketDo> {
    return this._loadItem(id);
  }

  /**
   * Gets all tickets matching the given restrictions.
   * @param restriction Filters which tickets to fetch. Must not be null.
   * @returns The tickets matching the restriction
   */
  list(restriction: TicketRestrictionDo): JQuery.Promise<TicketDo[]> {
    return this._listItems(restriction);
  }

  /**
   * Creates a new ticket.
   * @param ticket The ticket to create. Must not be null.
   * @returns the created ticket
   */
  create(ticket: TicketDo): JQuery.Promise<TicketDo> {
    return this._createItem(ticket);
  }

  /**
   * Updates an existing ticket.
   * @param ticket The ticket to update. Must not be null.
   * @returns The updated ticket
   */
  store(ticket: TicketDo): JQuery.Promise<TicketDo> {
    return this._storeItem(ticket.id, ticket);
  }

  /**
   * Deletes a ticket.
   * @param id The id of the ticket to delete. Must not be null.
   */
  remove(id: string): JQuery.Promise<void> {
    return this._removeItem(id);
  }
}
