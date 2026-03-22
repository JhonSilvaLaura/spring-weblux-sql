package ap1.jhon.silva.service.Impl;

import ap1.jhon.silva.model.product;
import ap1.jhon.silva.repository.productRepository;
import ap1.jhon.silva.service.IProduct;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Service
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class ImplProduct  implements IProduct {
    @Autowired
    private productRepository repo;

    @Override
    public Flux<product> findAll() {
        log.info("Find all products");
        return repo.findAll();
    }

    @Override
    public Mono<product> findById(int id) {
        return repo.findById(id);
    }

    @Override
    public Mono<product> findByNombre(String nombre) {

        return repo.findByNombre(nombre)
                .doOnNext(p -> log.info("Producto encontrado: {}", p.getNombre()))
                .switchIfEmpty(Mono.defer(() -> {
                    log.info("Producto no encontrado: {}", nombre);
                    return Mono.error(new RuntimeException("No existe el producto con nombre: " + nombre));
                }));
    }

    @Override
    public Mono<product> save(product product) {
        return  repo.save(product);
    }

    @Override
    public Mono<product> update(product product) {
        return repo.save(product);
    }

    @Override
    public Mono<product> EliminadoLogico(Integer id) {
         return repo.findById(id)
                 .flatMap(product -> {
                         product.setActivo(false);
                         return repo.save(product);

                 })
                 .switchIfEmpty(Mono.error(()-> new RuntimeException("No existe el producto con el id: " + id)));
    }
}
