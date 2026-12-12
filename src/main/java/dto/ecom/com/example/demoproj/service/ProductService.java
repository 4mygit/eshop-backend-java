package dto.ecom.com.example.demoproj.service;

import dto.ecom.com.example.demoproj.dao.ProductDaoInt;
import dto.ecom.com.example.demoproj.dao.UserDaoInt;
import dto.ecom.com.example.demoproj.entity.Product;
import dto.ecom.com.example.demoproj.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private ProductDaoInt productDaoInt;

    @Autowired
    public ProductService(ProductDaoInt productDaoInt) {
        this.productDaoInt = productDaoInt;
    }

    public List<Product> findAll(){
        return productDaoInt.findAll();
    }

}
