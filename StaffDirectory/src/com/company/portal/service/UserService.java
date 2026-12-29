package com.company.portal.service;

import java.util.List;
import com.company.portal.model.User;
import com.company.portal.web.RegistrationForm;

/** Business operations on users. */
public interface UserService {

    User register(RegistrationForm form);

    boolean isLoginIdTaken(String loginId);

    User authenticate(String loginId, String password);

    User findById(Long id);

    List<User> findAll();

    List<User> readDatabaseTable();

}
