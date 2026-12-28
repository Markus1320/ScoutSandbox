import {StaticLookupCall} from "@eclipse-scout/core";

export class TicketPriorityLookupCall extends StaticLookupCall<string> {
  protected override _data(): any[] {
    return [['low', 'Low'], ['medium', 'Medium'], ['high', 'High']];
  }
}
