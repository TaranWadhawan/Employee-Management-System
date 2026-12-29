package com.company.portal.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.company.portal.model.User;

/** Hibernate data access. Transactions are opened by the service layer. */
@Repository
public class HibernateUserDao implements UserDao {

    @Autowired
    private SessionFactory sessionFactory;

    private Session session() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public void save(User user) {
        session().save(user);
        session().flush();
    }

    @Override
    public User findById(Long id) {
        return (User) session().get(User.class, id);
    }

    @Override
    public User findByLoginId(String loginId) {
        return (User) session().createCriteria(User.class)
                .add(Restrictions.eq("loginId", loginId))
                .uniqueResult();
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<User> findAll() {
        return session().createCriteria(User.class).addOrder(Order.asc("name")).list();
    }
}
