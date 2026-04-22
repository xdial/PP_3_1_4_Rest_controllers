package academy.kata.PP_3_1_4_Rest.controller;

import academy.kata.PP_3_1_4_Rest.dtos.UserDtoRegistration;
import academy.kata.PP_3_1_4_Rest.dtos.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import academy.kata.PP_3_1_4_Rest.service.UserService;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {

    private UserService userService;

    @Autowired
    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    //REGISTRATION NEW USER REST
    @PostMapping
    public ResponseEntity<UserDto> registerUser(@RequestBody UserDtoRegistration userDtoRegistration) {
        userService.regUser(userDtoRegistration);
        UserDto userDto = userService.findByEmail(userDtoRegistration.getEmail());
        return ResponseEntity.ok(userDto);
    }
}

