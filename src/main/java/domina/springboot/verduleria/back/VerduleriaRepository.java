package domina.springboot.verduleria.back;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;

public interface VerduleriaRepository extends CrudRepository<Verdura, Long>, PagingAndSortingRepository<Verdura, Long> {

    Optional<Verdura> findByIdAndOwner(Long id, String owner);

    Page<Verdura> findByOwner (String owner, PageRequest pageRequest);
} 
