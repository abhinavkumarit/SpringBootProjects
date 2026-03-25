package com.springbootjpa.bootjpaexample.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.springbootjpa.bootjpaexample.Entity.User;
@Repository
public interface UserRepositary extends JpaRepository<User, Integer>{

    List<User>findByCity(String city);
}
