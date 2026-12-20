package org.eclipse.scout.apps.helloscoutjs.db.setup.table;

import org.eclipse.scout.apps.helloscoutjs.db.setup.IDatabaseObject;

public interface IGenerateTable extends IDatabaseObject {

  String getSchemaName();

  String createSQLInternal();

}
