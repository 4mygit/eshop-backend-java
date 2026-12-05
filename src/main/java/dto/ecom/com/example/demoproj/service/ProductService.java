package dto.ecom.com.example.demoproj.service;

import dto.ecom.com.example.demoproj.dao.ProductDaoInt;
import dto.ecom.com.example.demoproj.dao.UserDaoInt;
import dto.ecom.com.example.demoproj.entity.Product;
import dto.ecom.com.example.demoproj.entity.User;

import java.util.List;
import java.util.Optional;

public class ProductService {

    private ProductDaoInt productDaoInt;

    public ProductService(ProductDaoInt productDaoInt) {
        this.productDaoInt = productDaoInt;
    }

    public List<Product> findAll(String email, String password){
        return productDaoInt.findAll();
    }

}
