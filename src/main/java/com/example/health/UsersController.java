package com.example.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;
import java.util.Arrays;

@RestController
/**
 * Controller exposing user-related endpoints backed by an in-memory list.
 */
public class UsersController {

        private final List<Map<String, Object>> users = Arrays.asList(
            Map.of("id", 1, "name", "Vijai"),
            Map.of("id", 2, "name", "Mani")
        );

    /**
     * Return all users from the in-memory list.
     * @return list of users as maps with `id` and `name`
     * @throws org.springframework.web.server.ResponseStatusException when the user list is null or empty
     */
    @GetMapping("/users")
    public List<Map<String, Object>> getAllUsers() {
        if (users == null) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR, "user list is null");
        }
        if (users.isEmpty()) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "no users available");
        }
        return users;
    }

    /**
     * Return a user by numeric id.
     * @param id path parameter representing user id; must be numeric
     * @return user map if found
     * @throws org.springframework.web.server.ResponseStatusException 400 if id is not numeric, 404 if user not found
     */
    @GetMapping("/users/{id}")
    public Map<String, Object> getUserById(@PathVariable String id) {
        int userId;
        try {
            userId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id must be a number");
        }

        if (users == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "user list is null");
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
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
    }
}
