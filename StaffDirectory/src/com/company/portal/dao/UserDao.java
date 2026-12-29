package com.company.portal.dao;

import java.util.List;
import com.company.portal.model.User;

/** Object access to users (implemented with Hibernate). */
public interface UserDao {

    void save(User user);

    User findById(Long id);

    User findByLoginId(String loginId);

    List<User> findAll();

}
