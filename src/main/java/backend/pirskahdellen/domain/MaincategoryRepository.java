package backend.pirskahdellen.domain;

import org.springframework.data.repository.CrudRepository;

public interface MaincategoryRepository extends CrudRepository<Maincategory, Long> {

    Maincategory findByName(String name);
}
