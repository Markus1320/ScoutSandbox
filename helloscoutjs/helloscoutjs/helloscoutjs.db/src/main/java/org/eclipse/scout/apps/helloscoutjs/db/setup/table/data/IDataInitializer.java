package org.eclipse.scout.apps.helloscoutjs.db.setup.table.data;

import org.eclipse.scout.rt.platform.ApplicationScoped;
import org.jooq.DSLContext;

@ApplicationScoped
public interface IDataInitializer {

  void initialize(DSLContext context);

  void addSamples(DSLContext context);
}
