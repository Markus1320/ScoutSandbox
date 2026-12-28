package org.eclipse.scout.apps.helloscoutjs.db.setup.table;

import org.eclipse.scout.apps.helloscoutjs.db.setup.AbstractTable;
import org.eclipse.scout.rt.platform.Order;
import org.jooq.impl.DSL;
import org.jooq.impl.SQLDataType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Order(1000)
public class CustomerTable extends AbstractTable {

  public static final String TABLE = "customer";

  public static final String CUSTOMER_ID = "customer_id";
  public static final String NAME = "name";
  public static final String EMAIL = "email";
  public static final String CITY = "city";

  @Override
  public String createSQLInternal() {
    return getContext().createTable(getName())
        .column(CUSTOMER_ID, SQLDataType.VARCHAR.length(36).nullable(false))
        .column(NAME, SQLDataType.VARCHAR.length(200).nullable(false))
        .column(EMAIL, SQLDataType.VARCHAR.length(200).nullable(true))
        .column(CITY, SQLDataType.VARCHAR.length(200).nullable(true))
        .constraints(DSL.constraint(getPKName()).primaryKey(CUSTOMER_ID))
        .getSQL();
  }

  @Override
  public String getName() {
    return TABLE;
  }

  @Override
  public Logger getLogger() {
    return LoggerFactory.getLogger(CustomerTable.class);
  }
}
