package com.company.portal.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.portal.dao.UserDao;
import com.company.portal.dao.UserReportDao;
import com.company.portal.model.Gender;
import com.company.portal.model.User;
import com.company.portal.util.LoginIds;
import com.company.portal.util.PasswordUtil;
import com.company.portal.web.RegistrationForm;

/** Business logic and transaction boundaries. */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private UserReportDao reportDao;

    /** The form must already have passed RegistrationValidator. */
    @Transactional
    @Override
    public User register(RegistrationForm form) {
        User user = new User();
        user.setName(form.getName().trim().replaceAll("\\s+", " "));
        user.setDateOfBirth(form.parsedDateOfBirth());
        user.setGender(Gender.valueOf(form.getGender()));
        user.setAddress(form.getAddress().trim());
        user.setState(form.getState());
        user.setCity(form.getCity());
        user.setLoginId(LoginIds.normalise(form.getLoginId()));
        user.setPasswordHash(PasswordUtil.hash(form.getPassword()));
        user.setCreatedAt(new Date());
        userDao.save(user);
        return user;
    }

    @Transactional(readOnly = true)
    @Override
    public boolean isLoginIdTaken(String loginId) {
        return userDao.findByLoginId(LoginIds.normalise(loginId)) != null;
    }

    /** Returns the user when the credentials are right, otherwise null. */
    @Transactional(readOnly = true)
    @Override
    public User authenticate(String loginId, String password) {
        User user = userDao.findByLoginId(LoginIds.normalise(loginId));
        return user != null && PasswordUtil.matches(password, user.getPasswordHash()) ? user : null;
    }

    @Transactional(readOnly = true)
    @Override
    public User findById(Long id) {
        return userDao.findById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public List<User> findAll() {
        return userDao.findAll();
    }

    @Override
    public List<User> readDatabaseTable() {
        return reportDao.readTable();
    }
}
