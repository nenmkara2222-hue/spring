package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.ecommerce.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.UUID;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testSearchByProductName() {
        String keyword = "caffe";
         List<Product> products = productRepository.searchByProductName(keyword);
        products.forEach(product -> {
            IO.println("Found product: " + product.getName() + " skuCode: " + product.getSkuCode() + " id: " + product.getId());
            IO.println("------------------------------------");
        });
    }

    @Test
    void testUpdateProductQuantity() {
        UUID productId = UUID.fromString("ed97f843-964e-430f-8843-4eb48206539e");
        Integer quantity = 10 + 1 + 1;
        productRepository.updateProductQuantity(productId, quantity);
    }

    @Test
    void testFindAvailableProductsAndSort() {
        // ASC => A-Z, 0-100
        // DESC => Z-A, 100-0
        Sort sort = Sort.by(Sort.Direction.DESC, "name");
        List<Product> products = productRepository.findAvailableProductsAndSort(true, sort);
        products.forEach(product -> {
            IO.println("Found product: " + product.getName() + " skuCode: " + product.getSkuCode() + " id: " + product.getId());
            IO.println("------------------------------------");
        });
    }

    @Test
    void testFindAvailableProductsUsingSQL() {
        List<Product> products = productRepository.findAvailableProductsUsingSQL(true, 0);
        products.forEach(product -> {
            IO.println("Found product: " + product.getName() + " skuCode: " + product.getSkuCode() + " id: " + product.getId());
            IO.println("------------------------------------");
        });
    }

    @Test
    void testFindAvailableProductsUsingJPQL() {
        List<Product> products = productRepository.findAvailableProductsUsingJPQL(true, 5);
        products.forEach(product -> {
            IO.println("Found product: " + product.getName() + " skuCode: " + product.getSkuCode() + " id: " + product.getId());
            IO.println("------------------------------------");
        });
    }
}