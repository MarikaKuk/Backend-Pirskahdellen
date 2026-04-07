package backend.pirskahdellen.domain;

import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface CraftRepository extends CrudRepository<Craft, Long> {

    List<Craft> findByStatusStatus(String status);

}
