package dto.ecom.com.example.demoproj.service;

import dto.ecom.com.example.demoproj.CategoryUpdateDTO;
//import dto.ecom.com.example.demoproj.dao.CategoryDao;
import dto.ecom.com.example.demoproj.dao.CategoryDaoInt;
import dto.ecom.com.example.demoproj.dto.CategoryCustomOutBoundDTO;
import dto.ecom.com.example.demoproj.dto.CategoryInboundDTO;
import dto.ecom.com.example.demoproj.dto.CategoryOutBoundDTO;
import dto.ecom.com.example.demoproj.dto.PatchDTO;
import dto.ecom.com.example.demoproj.entity.Category;
//import dto.ecom.com.example.demoproj.mapper.CategoryMapper;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoryService implements CategoryServicesInt{
    private CategoryDaoInt categoryDao;

    @Autowired
    private ModelMapper modelMapper;

      @Autowired
    //private CategoryMapper categoryMapper;
    public CategoryService(CategoryDaoInt theCategoryDao){

        categoryDao = theCategoryDao;
    }

    public List<CategoryCustomOutBoundDTO> findAll(){
         List<Category> categories = categoryDao.findAll();
        Category theCategory = new Category(); // The entity model class object

        return categories.stream()
                   .map(category -> {
                       CategoryCustomOutBoundDTO  customDTO =  modelMapper.map(category, CategoryCustomOutBoundDTO.class);
                       int calcualtedValueNotInDBTable = 50;
                       customDTO.setId(calcualtedValueNotInDBTable);
                        return customDTO;
                   }).collect(Collectors.toList());
    }

    public CategoryOutBoundDTO findById(int theCategory){

        Category obj = null;
       Optional<Category> category = categoryDao.findById(theCategory);
       obj = category.get();
                    int id = obj.getId();
                    String categoryName = obj.getCategory();
                    String typeName = obj.getType();
                    int calcualtedValueNotInDBTable = 50;
        CategoryOutBoundDTO  customDTO = modelMapper.map(obj, CategoryOutBoundDTO.class);

                    return customDTO;

    }

   //public Category getCategoryData(int theCategory){
        public void getCategoryData(int theCategory){


    // return this.findById(theCategory);


    }


    @Transactional
    public CategoryOutBoundDTO save(CategoryInboundDTO categoryInboundDTO){
        Category theCategory = new Category(); // The entity model class object
        modelMapper.map(categoryInboundDTO, theCategory);

        Category categories = categoryDao.save(theCategory);
        int id = categories.getId();
        String categoryName = categories.getCategory();
        String typeName = categories.getType();
        //int calcualtedValueNotInDBTable = 50;
        return new CategoryOutBoundDTO(categoryName, typeName);


    }

    @Transactional
    public CategoryOutBoundDTO update(int id, CategoryInboundDTO categoryInboundDTO) {

        Category theCategory = new Category();

        modelMapper.map(categoryInboundDTO, theCategory);

        theCategory.setId(id);

        Category categories = categoryDao.save(theCategory);

        return new CategoryOutBoundDTO(
                categories.getCategory(),
                categories.getType());
    }

    @Transactional
    public Category newSave(Category theCategory){
        return categoryDao.save(theCategory);

    }

    @Transactional
    public PatchDTO partialUpdate(int id, PatchDTO patchDTO){
        //Category patchedEmployee = this.getCategoryData(id);
        Optional<Category> category = categoryDao.findById(id);
        Category obj = null;

        if (category == null) {
            throw new RuntimeException("Category id not found - " + id);
        }
        obj = category.get();
       // int id = obj.getId();
        String categoryName = obj.getCategory();
        String typeName = obj.getType();
        int calcualtedValueNotInDBTable = 50;

        modelMapper.map(patchDTO,Category.class);


        modelMapper.map(patchDTO,obj);

        Category categories = categoryDao.save(obj);

        return new PatchDTO( obj.getCategory(),
                obj.getType());

        //return patchDTO;

    }

    @Transactional
    public CategoryOutBoundDTO Old_save(Category theCategory){
        Category categories = categoryDao.save(theCategory);
        int id = categories.getId();
        String categoryName = categories.getType();
        String typeName = categories.getType();
        int calcualtedValueNotInDBTable = 50;
        return new CategoryOutBoundDTO(categoryName, typeName);


    }


    @Transactional
    @Override
    public void deleteById(int theId) {
        categoryDao.deleteById(theId);
    }
}
