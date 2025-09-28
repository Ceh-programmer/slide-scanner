package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JdbcUserDaoTest extends BaseDaoTest {
    protected static final User USER_1 = new User("equite", "$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem", "ROLE_USER",
            "555-555-1234", "arminius@teutoburg", "123 Cherusci Way");
    protected static final User USER_2 = new User("admin", "$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem", "ROLE_ADMIN",
            "555-555-5678", "caesar@rubicon", "456 Via Sacra");
    protected static final User USER_3 = new User("Vgoth", "$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem", "ROLE_USER",
            "123-456-7890", "alaric@moesia.com", "789 Danube Delta");

    private JdbcUserDao dao;

    @BeforeEach
    public void setup() {
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        dao = new JdbcUserDao(jdbcTemplate);

    }

    @Test
    public void getUserByUsername_given_null_returns_null_user() {
        User user = dao.getUserByUsername(null);
        assertNull(user, "getUserByUsername with null username did not return null user");
    }

    @Test
    public void getUserByUsername_given_invalid_username_returns_null_user() {
        User user = dao.getUserByUsername("invalid");
        assertNull(user, "getUserByUsername with invalid username did not return null user");
    }

    @Test
    public void getUserByUsername_given_valid_user_returns_correct_user() {
        User actualUser = dao.getUserByUsername(USER_1.getUsername());

        User expectedUser = new User(USER_1);
        expectedUser.setId(actualUser.getId());
        expectedUser.setHashedPassword(actualUser.getHashedPassword());

        assertEquals(expectedUser, actualUser,
                "getUserByUsername with valid username did not return correct user");
    }

    @Test
    public void getUserById_given_invalid_user_id_returns_null() {
        User user = dao.getUserById(-1);
        assertNull(user, "getUserById with invalid userId did not return null user");
    }

    @Test
    public void getUserById_given_valid_user_id_returns_user() {
        User expectedUser = new User(USER_1);
        expectedUser.setId(1);

        User actualUser = dao.getUserById(1);
        assertEquals(expectedUser, actualUser, "getUserById with valid id did not return correct user");
    }

    @Test
    public void findAll_returns_all_users() {
        List<User> users = dao.getUsers();

        assertNotNull(users, "getUsers returned a null list of users");
        assertEquals(3, users.size(), "getUsers returned a list with the incorrect number of users");

        User expectedUser1 = new User(USER_1);
        expectedUser1.setId(1);

        User expectedUser2 = new User(USER_2);
        expectedUser2.setId(2);

        User expectedUser3 = new User(USER_3);
        expectedUser3.setId(3);

        assertEquals(expectedUser1, users.get(0), "getUsers returned a list in incorrect order");
        assertEquals(expectedUser2, users.get(1), "getUsers returned a list in incorrect order");
        assertEquals(expectedUser3, users.get(2), "getUsers returned a list in incorrect order");
    }

    @Test
    public void create_user_with_null_username() {
        try {
            dao.createUser(new User(null, USER_3.getHashedPassword(), "ROLE_USER"));
            fail("Expected createUser() with null username to throw DaoException, but it didn't throw any exception");
        } catch (DaoException e) {
            // expected condition
        } catch (Exception e) {
            fail("Expected createUser() with null username to throw DaoException, but threw a different exception");
        }
    }

    @Test
    public void create_user_with_existing_username() {
        try {
            dao.createUser(new User(USER_1.getUsername(), USER_3.getHashedPassword(), "ROLE_USER"));
            fail("Expected createUser() with existing username to throw DaoException, but it didn't throw any exception");
        } catch (DaoException e) {
            // expected condition
        } catch (Exception e) {
            fail("Expected createUser() with existing username to throw DaoException, but threw a different exception");
        }
    }

    @Test
    public void create_user_with_null_password() {
        try {
            dao.createUser(new User(USER_3.getUsername(), null, "ROLE_USER"));
            fail("Expected createUser() with null password to throw DaoException, but it didn't throw any exception");
        } catch (DaoException e) {
            // expected condition
        } catch (Exception e) {
            fail("Expected createUser() with null password to throw DaoException, but threw a different exception");
        }
    }

    @Test
    public void create_user_creates_a_user() {
        User newUser = new User("new_user", "password", "ROLE_USER");
        newUser.setEmailAddress("new_user@example.com");
        newUser.setPhoneNumber("123-456-7890");
        newUser.setShippingAddress("999 Test Street");

        User user = dao.createUser(newUser);
        assertNotNull(user, "Call to create should return non-null user");

        User actualUser = dao.getUserById(user.getId());
        assertNotNull(actualUser, "Call to getUserById after call to create should return non-null user");

        newUser.setId(actualUser.getId());
        actualUser.setHashedPassword(newUser.getHashedPassword()); // reset password back to unhashed password for testing
        assertEquals(newUser, actualUser);
    }
    @Test
    public void getUserByEmailAddress_given_invalid_email_returns_null_user() {
        User user = dao.getUserByEmailAddress("not_a_real_email@example.com");
        assertNull(user);
    }
    @Test
    public void getUserByEmailAddress_given_valid_email_returns_correct_user() {
        User expectedUser = new User(USER_1);
        expectedUser.setId(1);

        User actualUser = dao.getUserByEmailAddress(USER_1.getEmailAddress());

        assertEquals(expectedUser, actualUser);
    }
}
