package org.eclipse.scout.apps.helloscoutjs.data.customer;

import jakarta.annotation.Generated;
import org.eclipse.scout.rt.dataobject.DoEntity;
import org.eclipse.scout.rt.dataobject.DoValue;
import org.eclipse.scout.rt.dataobject.TypeName;

@TypeName("helloscoutjs.CustomerRestriction")
public class CustomerRestrictionDo extends DoEntity {

    public DoValue<String> name() {
        return doValue("name");
    }

    public DoValue<String> city() {
        return doValue("city");
    }

    /* **************************************************************************
     * GENERATED CONVENIENCE METHODS
     * *************************************************************************/

    @Generated("DoConvenienceMethodsGenerator")
    public CustomerRestrictionDo withName(String name) {
        name().set(name);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getName() {
        return name().get();
    }

    @Generated("DoConvenienceMethodsGenerator")
    public CustomerRestrictionDo withCity(String city) {
        city().set(city);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getCity() {
        return city().get();
    }
}
