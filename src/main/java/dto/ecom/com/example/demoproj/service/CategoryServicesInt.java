package dto.ecom.com.example.demoproj.service;

import dto.ecom.com.example.demoproj.CategoryUpdateDTO;
import dto.ecom.com.example.demoproj.dto.CategoryCustomOutBoundDTO;
import dto.ecom.com.example.demoproj.dto.CategoryInboundDTO;
import dto.ecom.com.example.demoproj.dto.CategoryOutBoundDTO;
import dto.ecom.com.example.demoproj.entity.Category;

import java.util.List;

public interface CategoryServicesInt{
    List<CategoryCustomOutBoundDTO> findAll();

   // void deleteCategoryById(int categoryId);

    CategoryOutBoundDTO findById(int theCategory);

    CategoryOutBoundDTO save(CategoryInboundDTO theCategory);
    //CategoryOutBoundDTO update(CategoryUpdateDTO categoryUpdateDTO);
     void deleteById(int theId);

}

