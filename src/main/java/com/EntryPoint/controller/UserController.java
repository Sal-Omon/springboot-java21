package src.main.java.com.EntryPoint.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping
    public String getAllUsers() {
        return "Getting all users";
    }

    @GetMapping
    public String getUserById(@PathVariable String id) {
        return "Getting user with id: " + id;
    }

    @PostMapping
    public String createUser(@RequestBody String userdata) {
        return "User created successfully " + userdata;
    }

    @PutMapping
    public String updateUser(@PathVariable String id, @RequestBody String userdata) {
        return "User with id: " + id + "updated successfully";
    }

    @DeleteMapping
    public String deleteUser(@PathVariable String id) {
        return "User with id: " + id + "deleted successfully";
    }
}
