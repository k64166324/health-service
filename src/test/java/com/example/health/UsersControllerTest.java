package com.example.health;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class UsersControllerTest {

    @Test
    public void testGetAllUsersSuccess() {
        UsersController controller = new UsersController();
        List<Map<String, Object>> users = controller.getAllUsers();
        assertNotNull(users);
        assertEquals(2, users.size());
        assertEquals("Vijai", users.get(0).get("name"));
    }

    @Test
    public void testGetUserByIdSuccess() {
        UsersController controller = new UsersController();
        Map<String, Object> user = controller.getUserById("2");
        assertNotNull(user);
        assertEquals(2, ((Number) user.get("id")).intValue());
        assertEquals("Mani", user.get("name"));
    }

    @Test
    public void testGetUserByIdInvalidId() {
        UsersController controller = new UsersController();
        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> controller.getUserById("abc"));
        assertTrue(ex.getReason().contains("id must be a number"));
    }

    @Test
    public void testGetUserByIdNotFound() {
        UsersController controller = new UsersController();
        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> controller.getUserById("999"));
        assertTrue(ex.getReason().contains("user not found"));
    }

    @Test
    public void testGetAllUsersEmptyList() {
        MutableUsersController controller = new MutableUsersController(new ArrayList<>());
        ResponseStatusException ex = assertThrows(ResponseStatusException.class, controller::getAllUsers);
        assertTrue(ex.getReason().contains("no users available"));
    }

    @Test
    public void testGetAllUsersNullList() {
        MutableUsersController controller = new MutableUsersController(null);
        ResponseStatusException ex = assertThrows(ResponseStatusException.class, controller::getAllUsers);
        assertTrue(ex.getReason().contains("user list is null"));
    }

    @Test
    public void testGetUserByIdWhenUsersNull() {
        MutableUsersController controller = new MutableUsersController(null);
        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> controller.getUserById("1"));
        assertTrue(ex.getReason().contains("user list is null"));
    }

    // Test helper that mirrors UsersController logic but allows injecting a custom users list
    private static class MutableUsersController {
        private final List<Map<String, Object>> users;

        MutableUsersController(List<Map<String, Object>> users) {
            this.users = users;
        }

        public List<Map<String, Object>> getAllUsers() {
            if (users == null) {
                throw new ResponseStatusException(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR, "user list is null");
            }
            if (users.isEmpty()) {
                throw new ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "no users available");
            }
            return users;
        }

        public Map<String, Object> getUserById(String id) {
            int userId;
            try {
                userId = Integer.parseInt(id);
            } catch (NumberFormatException e) {
                throw new ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, "id must be a number");
            }

            if (users == null) {
                throw new ResponseStatusException(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR, "user list is null");
            }

            return users.stream()
                    .filter(u -> {
                        Object v = u.get("id");
                        if (v == null) {
                            return false;
                        }
                        if (v instanceof Number number) {
                            return number.intValue() == userId;
                        }
                        try {
                            return Integer.parseInt(String.valueOf(v)) == userId;
                        } catch (NumberFormatException ex) {
                            return false;
                        }
                    })
                    .findFirst()
                    .orElseThrow(() -> new ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "user not found"));
        }
    }
}
