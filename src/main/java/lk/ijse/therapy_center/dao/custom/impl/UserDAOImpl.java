package lk.ijse.therapy_center.dao.custom.impl;

import lk.ijse.therapy_center.config.FactoryConfiguration;
//import lk.ijse.therapy_center.config.HibernateUtil;
import lk.ijse.therapy_center.dao.custom.UserDAO;
import lk.ijse.therapy_center.entity.User;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class UserDAOImpl implements UserDAO {

    @Override
    public User findByUsername(String username) throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();

        try {
            String hql = "FROM User u WHERE u.username = :username";
            Query<User> query = session.createQuery(hql, User.class);
            query.setParameter("username", username);
            List<User> results = query.list();
            return results.isEmpty() ? null : results.get(0);

        } finally {
            session.close();
        }
    }

    @Override
    public boolean save(User entity) throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();

        try {
            session.beginTransaction();
            session.save(entity);
            session.getTransaction().commit();
            return true;

        } catch (Exception e) {
            session.getTransaction().rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean add(User entity) throws Exception {
        return false;
    }

    @Override
    public boolean update(User entity) throws Exception {
        return false;
    }

    @Override
    public boolean delete(String id) throws Exception {
        return false;
    }

    @Override
    public User search(String id) throws Exception {
        return null;
    }

    @Override
    public List<User> getAll() throws Exception {
        return List.of();
    }
}