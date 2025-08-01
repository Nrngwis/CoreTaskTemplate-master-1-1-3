package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;
import jm.task.core.jdbc.util.Util;

import java.sql.SQLException;


public class Main extends User {
    private static final UserService userServiceMain = new UserServiceImpl();
    public static void main(String[] args) throws SQLException {
        //Util.getConnection();
        userServiceMain.createUsersTable();
        userServiceMain.saveUser( "Ivan", "Antonov", (byte) 5);
        userServiceMain.saveUser("Denis", "Petrov", (byte) 21);
        userServiceMain.saveUser("Savely", "Budkov", (byte) 31);
        userServiceMain.saveUser("Oleg", "Polozov", (byte) 32);
        userServiceMain.getAllUsers();
        userServiceMain.cleanUsersTable();
        userServiceMain.dropUsersTable();

        // реализуйте алгоритм здесь
    }
}
