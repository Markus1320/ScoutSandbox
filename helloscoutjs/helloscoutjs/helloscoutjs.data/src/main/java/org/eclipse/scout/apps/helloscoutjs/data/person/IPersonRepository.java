package org.eclipse.scout.apps.helloscoutjs.data.person;

import java.util.Optional;
import java.util.stream.Stream;

import org.eclipse.scout.rt.platform.ApplicationScoped;

@ApplicationScoped
public interface IPersonRepository {

  void store(String id, PersonDo person);

  Stream<PersonDo> list(PersonRestrictionDo restrictions, int numberOfRows);

  Optional<PersonDo> getById(String id);

  int remove(String id);

  PersonDo create(PersonDo person);
}
