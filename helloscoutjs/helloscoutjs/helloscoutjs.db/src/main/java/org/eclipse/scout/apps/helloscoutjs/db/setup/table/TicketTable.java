package org.eclipse.scout.apps.helloscoutjs.db.setup.table;

import org.eclipse.scout.apps.helloscoutjs.db.setup.AbstractTable;
import org.eclipse.scout.rt.platform.Order;
import org.jooq.impl.DSL;
import org.jooq.impl.SQLDataType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Order(2000)
public class TicketTable extends AbstractTable {

  public static final String TABLE = "ticket";

  public static final String TICKET_ID = "ticket_id";
  public static final String TITLE = "title";
  public static final String PRIORITY = "priority";
  public static final String STATUS = "status";
  public static final String CUSTOMER_ID = "customer_id";

  @Override
  public String createSQLInternal() {
    return getContext().createTable(getName())
      .column(TICKET_ID, SQLDataType.VARCHAR.length(36).nullable(false))
      .column(TITLE, SQLDataType.VARCHAR.length(200).nullable(false))
      .column(STATUS, SQLDataType.VARCHAR.length(200).nullable(true))
      .column(PRIORITY, SQLDataType.VARCHAR.length(200).nullable(true))
      .column(CUSTOMER_ID, SQLDataType.VARCHAR(36).nullable(false))
      .constraints(
        DSL.constraint(getPKName()).primaryKey(TICKET_ID),
        DSL.constraint("ticket_customer_fk")
          .foreignKey(DSL.name(CUSTOMER_ID))
          .references(DSL.name(getSchemaName(), CustomerTable.TABLE), DSL.name(CUSTOMER_ID)))
      .getSQL();
  }

  @Override
  public String getName() {
    return TABLE;
  }

  @Override
  public Logger getLogger() {
    return LoggerFactory.getLogger(TicketTable.class);
  }
}
