package com.myselfcompany.learning_demo.mapper;

import com.myselfcompany.learning_demo.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapping {
    @Insert("insert into user (name, email) values (#{name}, #{email})")
    int insertUser(User user);

    @Select("select * from user")
    List<User> findAll();
}
