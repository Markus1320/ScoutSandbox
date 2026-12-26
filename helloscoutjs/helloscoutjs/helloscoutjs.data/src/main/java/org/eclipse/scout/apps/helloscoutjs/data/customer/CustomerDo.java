package org.eclipse.scout.apps.helloscoutjs.data.customer;

import jakarta.annotation.Generated;
import org.eclipse.scout.rt.dataobject.DoEntity;
import org.eclipse.scout.rt.dataobject.DoValue;
import org.eclipse.scout.rt.dataobject.TypeName;

@TypeName("helloscoutjs.Customer")
public class CustomerDo extends DoEntity {

    public DoValue<String> name() {
        return doValue("name");
    }

    public DoValue<String> id() {
        return doValue("id");
    }

    public DoValue<String> email() {
        return doValue("email");
    }

    public DoValue<String> city() {
        return doValue("city");
    }

    /* **************************************************************************
     * GENERATED CONVENIENCE METHODS
     * *************************************************************************/

    @Generated("DoConvenienceMethodsGenerator")
    public CustomerDo withName(String name) {
        name().set(name);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getName() {
        return name().get();
    }

    @Generated("DoConvenienceMethodsGenerator")
    public CustomerDo withId(String id) {
        id().set(id);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getId() {
        return id().get();
    }

    @Generated("DoConvenienceMethodsGenerator")
    public CustomerDo withEmail(String email) {
        email().set(email);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getEmail() {
        return email().get();
    }

    @Generated("DoConvenienceMethodsGenerator")
    public CustomerDo withCity(String city) {
        city().set(city);
        return this;
    }

    @Generated("DoConvenienceMethodsGenerator")
    public String getCity() {
        return city().get();
    }
}
