package com.example.uTaste;

import com.example.uTaste.model.User;
import com.example.uTaste.model.UserManager;
import com.example.uTaste.util.Role;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class UserManagerTest {

    @Test
    void sanityCheck() {
        assertEquals(4, 2 + 2);
    }

    @BeforeEach
    void resetUsers() {
        // Reset the static list before each test
        ArrayList<User> list = UserManager.getUsers();
        list.clear();

        // Default users (copied from UserManager)
        list.add(new User("Admin", "", "admin@utaste.com", "admin-pwd", Role.ADMINISTRATOR));
        list.add(new User("Chef", "", "chef@utaste.com", "chef-pwd", Role.CHEF));
    }

    @Test
    void testAddUserSuccess() {
        User newUser = new User("John", "Doe", "john@utaste.com", "1234", Role.WAITER);

        boolean result = UserManager.addUser(newUser);

        assertTrue(result);
        assertEquals(3, UserManager.getUsers().size());
    }

    @Test
    void testAddUserDuplicateEmail() {
        User duplicateUser = new User("Admin2", "X", "admin@utaste.com", "xxx", Role.WAITER);

        boolean result = UserManager.addUser(duplicateUser);

        assertFalse(result); // cannot add duplicate
        assertEquals(2, UserManager.getUsers().size());
    }

    @Test
    void testAddWaiter() {
        boolean result = UserManager.addWaiter("Alice", "Blue", "alice@u.com", "pass");

        assertTrue(result);
        User added = UserManager.getUsers().get(2);
        assertEquals(Role.WAITER, added.getRole());
    }

    @Test
    void testRemoveUser() {
        boolean result = UserManager.removeUser("chef@utaste.com");

        assertTrue(result);
        assertEquals(1, UserManager.getUsers().size());
    }

    @Test
    void testRemoveUserNotFound() {
        boolean result = UserManager.removeUser("nobody@xxx.com");

        assertFalse(result); // no user removed
        assertEquals(2, UserManager.getUsers().size());
    }

    @Test
    void testAuthenticateUnknownUser() {
        User result = null;
        for (User u : UserManager.getUsers()) {
            if (u.getEmail().equals("unknown@mail.com")) result = u;
        }
        assertNull(result);
    }

    @Test
    void testRemoveUserUnknownEmail() {
        boolean result = UserManager.removeUser("unknown@mail.com");
        assertFalse(result);
    }

    @Test
    void testChangePasswordUserNotFound(){
        boolean result = UserManager.changePassword("notfound@mail.com", "newpass");
        assertFalse(result);
    }

    @Test
    void testUpdateUserSuccess() {
        boolean result = UserManager.updateUser(
                "admin@utaste.com",
                "New",
                "Admin",
                "newadmin@utaste.com",
                "newpass"
        );

        assertTrue(result);

        User updated = UserManager.getUsers().get(0);
        assertEquals("New", updated.getFirstName());
        assertEquals("newadmin@utaste.com", updated.getEmail());
    }

    @Test
    void testUpdateUserDuplicateEmail() {
        boolean result = UserManager.updateUser(
                "admin@utaste.com",
                "X",
                "Y",
                "chef@utaste.com", // email already taken
                "0000"
        );

        assertFalse(result);
    }
}
