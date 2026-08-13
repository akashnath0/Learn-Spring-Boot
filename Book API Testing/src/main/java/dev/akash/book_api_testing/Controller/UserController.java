package dev.akash.book_api_testing.Controller;

import dev.akash.book_api_testing.Entity.User;
import dev.akash.book_api_testing.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public Map<String , String> register(@RequestBody User user) {
        var msg = userService.registerUser(user);
        return Map.of("message ", msg);
    }

    @GetMapping("/all")
    public List<User> getAllUser() {
        return userService.getAllUser();
    }
}
