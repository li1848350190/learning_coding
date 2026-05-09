package com.myselfcompany.learning_demo.service;

import com.myselfcompany.learning_demo.mapper.UserMapping;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.myselfcompany.learning_demo.entity.User;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserMapping {
    @Autowired
    private UserMapping userMapping;

    @Override
    @Transactional
    public int insertUser(User user) {
        return userMapping.insertUser(user);
    }

    @Override
    @Transactional
    public List<User> findAll() {
        return userMapping.findAll();
    }
}
