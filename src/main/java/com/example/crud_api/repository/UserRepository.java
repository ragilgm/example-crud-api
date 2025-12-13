package com.example.crud_api.repository;

import com.example.crud_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    List<User> findByFullNameAndIsDelFalse(String fullName);

    List<User> findByIsDelFalse();
    Optional<User> findByIdAndIsDelFalse(Long id);


//    SELECT * FROM user where age>20 and ange <30;

    @Query("Select u from User u where u.age>:minAge and u.age<:maxAge")
    User findByAge(@Param("minAge") Integer minAge ,@Param("maxAge")  Integer maxAge);

}
