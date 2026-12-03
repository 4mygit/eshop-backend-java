package dto.ecom.com.example.demoproj.restcontroller;

import dto.ecom.com.example.demoproj.CategoryUpdateDTO;
import dto.ecom.com.example.demoproj.dto.CategoryCustomOutBoundDTO;
import dto.ecom.com.example.demoproj.dto.CategoryInboundDTO;
import dto.ecom.com.example.demoproj.dto.CategoryOutBoundDTO;
import dto.ecom.com.example.demoproj.dto.PatchDTO;
import dto.ecom.com.example.demoproj.entity.Category;
import dto.ecom.com.example.demoproj.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/v1/api")
@CrossOrigin(origins = "http://localhost:3000") // Applies to all methods in this controller
public class TestRestAPI {

    private CategoryService categoryService;


    // <-- MAKE SURE THIS LINE IS PRESENT

    @Autowired
    public TestRestAPI(CategoryService thecategoryService){
        categoryService = thecategoryService;
        //jsonMapper = theJsonMapper;
    }
    @GetMapping("/testapi")
        public String getTestApi(){
        return "This is test for API";
    }


    @PostMapping("/addcat")
    public void addCategory(@RequestBody Category theCategory) {

        // also just in case they pass an id in JSON ... set id to 0
        // this is to force a save of new item ... instead of update

      //  theCategory.setId(0);

        //Category dbEmployee = categoryService.save(theCategory);

        //return dbEmployee;
    }




/****************************************************   CRUD *****************************************/

@GetMapping("/category")
public ResponseEntity<List<CategoryCustomOutBoundDTO>> findAll(){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(categoryService.findAll());
    // or    return new ResponseEntity<>(dbEmployee, HttpStatus.CREATED);

}

  @GetMapping("/categories/{empid}")
   public ResponseEntity<CategoryOutBoundDTO>  findById(@PathVariable int empid){
        // Category  theCategory = categoryService.findById(empid);
       // return categoryService.findById(empid);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(categoryService.findById(empid));
    }



    @PostMapping("/addcatdto")
    public ResponseEntity<CategoryOutBoundDTO>  addCategory(@RequestBody CategoryInboundDTO categoryInboundDTO) {

        CategoryOutBoundDTO dbEmployee = categoryService.save(categoryInboundDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(dbEmployee);
        // or         return new ResponseEntity<>(dbEmployee, HttpStatus.CREATED);
        //return dbEmployee;
    }


    /* PUT Operation for Update all fields*/

    @PutMapping ("/update/{id}")
    public ResponseEntity<CategoryOutBoundDTO> updateAllFields(@PathVariable int id, @RequestBody CategoryInboundDTO cat) {

        // also just in case they pass an id in JSON ... set id to 0
        Category theCategory = new Category(); // The entity model class object


        //CategoryOutBoundDTO updated = categoryService.update(id,cat); // id is set → UPDATE, not INSERT
        return ResponseEntity.status(HttpStatus.OK)
                .body(categoryService.update(id,cat));
        // or         return new ResponseEntity<>(dbEmployee, HttpStatus.OK);

    }


   @PatchMapping("/updatesingle/{id}")
     public ResponseEntity<PatchDTO>  updateSelectedField(@PathVariable int id,  @RequestBody PatchDTO patchDTO) {

        //PatchDTO category = categoryService.partialUpdate(id, patchDTO);
       return ResponseEntity.status(HttpStatus.OK)
               .body(categoryService.partialUpdate(id, patchDTO));

      // return category;
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable int id) {
        CategoryOutBoundDTO category =   categoryService.findById(id);
        // throw exception if null

        if (category == null) {
            try {
                throw new RuntimeException("Employee id not found - " + id);
            }catch (Exception e){
                System.out.println(e);
            }
            finally{
              //  return "{\"message\":\"Record could not be found\"}";
                return new ResponseEntity<>("{\"message\":\"Record could not be found\"}", HttpStatus.OK);
            }
        }

        categoryService.deleteById(id);

     //   return "The record no "+id+" has been deleted";

        return new ResponseEntity<>("The record no "+id+" has been deleted", HttpStatus.OK);

    }

}




