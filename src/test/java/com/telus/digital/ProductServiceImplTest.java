package com.telus.digital;

import com.telus.digital.entity.Product;
import com.telus.digital.repository.ProductRepository;
import com.telus.digital.service.ProductService;
import com.telus.digital.service.ProductServiceImpl;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.Extension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
//@RunWith(SpringRunner.class)
class ProductServiceImplTest {
    @Mock
   ProductRepository productRepository;
@InjectMocks
    ProductServiceImpl productService ;
//    @BeforeEach
//    void set(){
//        MockitoAnnotations.initMocks(this);
//    }
    @Test
    void getAllProductsById() {
        Product p1 = new Product(UUID.randomUUID(), "apple", "food", 23L, 32);
        Product p2 = new Product(UUID.randomUUID(), "apple", "food", 23L, 32);
        List<Product> products = List.of(p1, p2);

        when(productRepository.findById(p1.getPId())).thenReturn(Optional.of(p1));

       Product pr= productService.getCustomerById(p1.getPId());
        verify(productRepository).findById(p1.getPId());//to verify mock object is calling


    }
    @ParameterizedTest
    @ValueSource(ints = {1,2,3,4,5})
    void test(int a){
      //  productService.add(1,2);
      // when(productService.add(1,1)).thenReturn(2);

        assertEquals(a+1,productService.add(a,1));
    }

    @Test
    void testGetCustomerById_whenProductExists_shouldReturnProduct() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        Product mockProduct = new Product(uuid,"apple","food",23l,43);
        Mockito.when(productRepository.findById(uuid)).thenReturn(Optional.of(mockProduct));
        Product result = productService.getCustomerById(uuid);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(uuid, result.getPId());
        Assertions.assertEquals(mockProduct, result);
    }
    @Test
    void testGetCustomerById_whenProductNotFound_shouldThrowException() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        Mockito.when(productRepository.findById(uuid)).thenReturn(Optional.empty());

        // Act & Assert
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            productService.getCustomerById(uuid);
        });
    }





    @Test


    void getAllProducts() {
        Product p1 = new Product(UUID.randomUUID(), "apple", "food", 23L, 32);
        Product p2 = new Product(UUID.randomUUID(), "apple", "food", 23L, 32);
        List<Product> products = List.of(p1, p2);

        when(productRepository.findAll()).thenReturn(products);

        //call actual method
        List<Product> allProducts = productService.getAllProducts();


        //check the result
        assertEquals(products, allProducts);
        //confirm method was called
        verify(productRepository).findAll();
        assertEquals(2, products.size());


    }

    @ParameterizedTest
    // @MethodSource("test24")
    @MethodSource("test2")
        //@ValueSource(ints = {1,2,3,4})
    void test23(int number) {
        if (number == 1) {
            System.out.println("passe cass");
        }
        if (number == 5) {
            System.out.println("pass cass");
        }
        System.out.println(number);

    }

    static List<Integer> test2() {
        return List.of(1, 2, 3, 4);
    }

    static List<Integer> test24() {
        return List.of(1, 2, 3, 4, 5, 5, 6);
    }


//    void testm() {
//        ArrayIndexOutOfBoundsException exception = assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
//            throw new ArrayIndexOutOfBoundsException("expected exception");
//        });
//        assertEquals("expected exception", exception.getMessage());
//    }

}
