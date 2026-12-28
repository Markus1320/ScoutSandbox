package org.eclipse.scout.apps.helloscoutjs.data.ticket;

import jakarta.annotation.Generated;
import org.eclipse.scout.rt.dataobject.DoEntity;
import org.eclipse.scout.rt.dataobject.DoValue;
import org.eclipse.scout.rt.dataobject.TypeName;

@TypeName("helloscoutjs.Ticket")
public class TicketDo extends DoEntity {

    public DoValue<String> title() {
        return doValue("title");
    }

    public DoValue<String> id() {
        return doValue("id");
    }

    public DoValue<String> status() {
        return doValue("status");
    }

    public DoValue<String> priority() {
        return doValue("priority");
    }

    public DoValue<String> customerId() {
        return doValue("customerId");
    }

    /* **************************************************************************
     * GENERATED CONVENIENCE METHODS
     * *************************************************************************/

    @Generated("DoConvenienceMethodsGenerator")
    public TicketDo withTitle(String title) {
        title().set(title);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getTitle() {
        return title().get();
    }

    @Generated("DoConvenienceMethodsGenerator")
    public TicketDo withId(String id) {
        id().set(id);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getId() {
        return id().get();
    }

    @Generated("DoConvenienceMethodsGenerator")
    public TicketDo withStatus(String status) {
        status().set(status);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getStatus() {
        return status().get();
    }

    @Generated("DoConvenienceMethodsGenerator")
    public TicketDo withPriority(String priority) {
        priority().set(priority);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getPriority() {
        return priority().get();
    }

    @Generated("DoConvenienceMethodsGenerator")
    public TicketDo withCustomerId(String customerId) {
        customerId().set(customerId);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getCustomerId() {
        return customerId().get();
    }
}
