package dto.ecom.com.example.demoproj.dao;

import dto.ecom.com.example.demoproj.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryDaoInt extends JpaRepository<Category,Integer> {

}
