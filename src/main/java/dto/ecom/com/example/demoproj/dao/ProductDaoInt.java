package dto.ecom.com.example.demoproj.dao;

import dto.ecom.com.example.demoproj.entity.Category;
import dto.ecom.com.example.demoproj.entity.Product;
import dto.ecom.com.example.demoproj.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductDaoInt extends JpaRepository<Product,Integer> {

}
