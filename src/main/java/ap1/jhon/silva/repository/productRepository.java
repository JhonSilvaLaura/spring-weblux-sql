package ap1.jhon.silva.repository;

import ap1.jhon.silva.model.product;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface productRepository  extends ReactiveCrudRepository<product,Integer> {
    Mono<product> findByNombre(String nombre);
}
