package org.example.ff.Controller;

import lombok.RequiredArgsConstructor;
import org.example.ff.Entity.User;
import org.example.ff.Service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping(path = "/create")
    public User create(@RequestBody User user) {
        return userService.create(user);
    }

    @GetMapping(path = "/all")
    public List<User> getAll() {
        return userService.getAll();
    }

    @GetMapping(path = "/get/{id}")
    public User getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @PutMapping(path = "/update/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) {
        return userService.update(id, user);
    }

    @DeleteMapping(path = "/delete/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
