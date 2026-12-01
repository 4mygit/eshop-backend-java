package dto.ecom.com.example.demoproj.dao;

import dto.ecom.com.example.demoproj.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDaoInt  extends JpaRepository<User,Integer> {

    Optional<User> findByEmailAndPassword(String email, String password);
}
