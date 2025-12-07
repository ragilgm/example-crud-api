package com.example.crud_api.repository;

import com.example.crud_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    List<User> findByFullName(String fullName);


//    SELECT * FROM user where age>20 and ange <30;

    @Query("Select User u where u.age>:minAge and u.age<:maxAge")
    User findByAge(@Param("minAge") Integer minAge ,@Param("maxAge")  Integer maxAge);

}
