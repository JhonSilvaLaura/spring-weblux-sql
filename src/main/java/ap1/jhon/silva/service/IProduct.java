package ap1.jhon.silva.service;

import ap1.jhon.silva.model.product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IProduct {


    Flux<product> findAll();
    Mono<product> findById(int id);
    Mono<product> findByNombre(String nombre);
    Mono<product> save(product product);
    Mono<product> update(product product);
    Mono<product> EliminadoLogico(Integer id);



}
