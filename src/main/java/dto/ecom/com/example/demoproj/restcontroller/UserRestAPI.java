package dto.ecom.com.example.demoproj.restcontroller;

import dto.ecom.com.example.demoproj.dto.CategoryCustomOutBoundDTO;
import dto.ecom.com.example.demoproj.entity.User;
import dto.ecom.com.example.demoproj.service.CategoryService;
import dto.ecom.com.example.demoproj.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api")
@CrossOrigin(origins = "http://localhost:8080") // Applies to all methods in this controller

public class UserRestAPI {

    private UserService userService;

    @Autowired
    public UserRestAPI(UserService theUserService){
        userService = theUserService;
        //jsonMapper = theJsonMapper;
    }


    @PostMapping ("/userlogin")
    public ResponseEntity<List<User>> findAll(){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.findAll());
        // or    return new ResponseEntity<>(dbEmployee, HttpStatus.CREATED);

    }
}
