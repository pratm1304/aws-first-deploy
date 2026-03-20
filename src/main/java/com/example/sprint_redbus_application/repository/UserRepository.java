package com.example.sprint_redbus_application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sprint_redbus_application.entity.User;
import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User,Integer>{

    Optional<User> findByUserName(String userName);

}
