package dto.ecom.com.example.demoproj.service;

import dto.ecom.com.example.demoproj.dao.UserDaoInt;
import dto.ecom.com.example.demoproj.dto.CategoryCustomOutBoundDTO;
import dto.ecom.com.example.demoproj.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private UserDaoInt userDaoInt;

    @Autowired
    public UserService(UserDaoInt theUserDaoInt){
        userDaoInt = theUserDaoInt;
    }

   public Optional<User> findAll(String email, String password){
        return userDaoInt.findByEmailAndPassword(email,password);
   }

}
