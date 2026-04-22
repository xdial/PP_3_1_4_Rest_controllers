package academy.kata.PP_3_1_4_Rest.controller;

import academy.kata.PP_3_1_4_Rest.dtos.UserDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import academy.kata.PP_3_1_4_Rest.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userServiceImpl) {
        this.userService = userServiceImpl;
    }

    @GetMapping
    public ResponseEntity<UserDto> user() {
        UserDto user = userService.userName();
        return ResponseEntity.ok(user);
    }
}
