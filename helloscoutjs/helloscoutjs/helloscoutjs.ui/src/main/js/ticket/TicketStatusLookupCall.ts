import {StaticLookupCall} from "@eclipse-scout/core";

export class TicketStatusLookupCall extends StaticLookupCall<string> {
  protected override _data(): any[] {
    return [['open', 'Open'], ['waiting', 'Waiting'], ['closed', 'Closed']];
  }
}
