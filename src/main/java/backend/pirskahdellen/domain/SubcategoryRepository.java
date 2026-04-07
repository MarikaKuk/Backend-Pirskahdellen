package backend.pirskahdellen.domain;

import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface SubcategoryRepository extends CrudRepository<Subcategory, Long> {

    List<Subcategory> findByMaincategoryName(String name);

}
