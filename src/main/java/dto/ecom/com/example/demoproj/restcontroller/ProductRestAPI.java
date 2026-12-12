package dto.ecom.com.example.demoproj.restcontroller;

import dto.ecom.com.example.demoproj.entity.Product;
import dto.ecom.com.example.demoproj.entity.User;
import dto.ecom.com.example.demoproj.service.ProductService;
import dto.ecom.com.example.demoproj.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:3000") // Applies to all methods in this controller
@RequestMapping("/api/vi")

public class ProductRestAPI {


        private ProductService productService;

        @Autowired
        public ProductRestAPI(ProductService theProductService){
            productService = theProductService;
            //jsonMapper = theJsonMapper;
        }


        @GetMapping("/products")
        public ResponseEntity<List<Product>> findAll(){

            return ResponseEntity.status(200)
                    .body(productService.findAll());
            // or    return new ResponseEntity<>(dbEmployee, HttpStatus.CREATED);

        }
    }


