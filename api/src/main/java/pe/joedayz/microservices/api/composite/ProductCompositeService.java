package pe.joedayz.microservices.api.composite;

import org.springframework.web.bind.annotation.GetMapping;

/**
 * @author Luis Balarezo
 **/
public interface ProductCompositeService {

    @GetMapping(value = "/product-composite/{productId}", produces = "application/json")
    ProductAggregate getProduct(int productId);
}
