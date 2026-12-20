package org.eclipse.scout.apps.helloscoutjs.db.setup.schema;

import org.eclipse.scout.apps.helloscoutjs.db.setup.AbstractDatabaseObject;

public abstract class AbstractSchema extends AbstractDatabaseObject implements IDatabaseSchema {

  @Override
  public void create() {
    getLogger().info("SQL-DEV create schema: {}", getName());
    super.create();
  }

  @Override
  public String getCreateSQL() {
    return getContext()
      .createSchema(getName())
      .getSQL();
  }

  @Override
  public void drop() {
    getContext()
      .dropSchemaIfExists(getName())
      .execute();
  }
}
