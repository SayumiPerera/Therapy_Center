package lk.ijse.therapy_center.dao.custom;

//import lk.ijse.therapy_center.config.HibernateUtil;
import lk.ijse.therapy_center.dao.CrudDAO;
import lk.ijse.therapy_center.entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface UserDAO extends CrudDAO<User> {
    User findByUsername(String username) throws Exception;
}
