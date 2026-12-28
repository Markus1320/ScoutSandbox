package org.eclipse.scout.apps.helloscoutjs.data.ticket;

import jakarta.annotation.Generated;
import org.eclipse.scout.rt.dataobject.DoEntity;
import org.eclipse.scout.rt.dataobject.DoValue;
import org.eclipse.scout.rt.dataobject.TypeName;

@TypeName("helloscoutjs.TicketRestriction")
public class TicketRestrictionDo extends DoEntity {

    public DoValue<String> title() {
        return doValue("title");
    }

    public DoValue<String> customerId() {
        return doValue("customerId");
    }

    /* **************************************************************************
     * GENERATED CONVENIENCE METHODS
     * *************************************************************************/

    @Generated("DoConvenienceMethodsGenerator")
    public TicketRestrictionDo withTitle(String title) {
        title().set(title);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getTitle() {
        return title().get();
    }

    @Generated("DoConvenienceMethodsGenerator")
    public TicketRestrictionDo withCustomerId(String customerId) {
        customerId().set(customerId);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getCustomerId() {
        return customerId().get();
    }
}
