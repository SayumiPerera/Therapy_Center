package lk.ijse.therapy_center.bo.custom;

import lk.ijse.therapy_center.bo.SuperBO;
import lk.ijse.therapy_center.dto.UserDTO;
import lk.ijse.therapy_center.entity.User;
import lk.ijse.therapy_center.exception.LoginException;
import lk.ijse.therapy_center.tm.UserTM;

import java.util.List;
import java.util.Map;

public interface UserBO extends SuperBO {

    boolean authenticate(String username, String rawPassword) throws LoginException, Exception;

    String getUserRole(String username) throws LoginException, Exception;

    void initializeDefaultUsers();

    User searchUserByEmail(String email);

    User searchUserByAdminEmail(String adMail);

    boolean updateUser(UserDTO userDTO);

    List<UserDTO> getAllUser();

    boolean deleteUser(String email);

    boolean addUser(UserDTO userDTO);

    String generateNextUserId();

    void initialize();

    boolean saveUser(UserDTO userDTO);

    UserTM getAllUsers();

    Map<String, String> getRecentUserLogins();



}