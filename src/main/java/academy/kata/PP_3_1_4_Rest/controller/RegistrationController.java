package academy.kata.PP_3_1_4_Rest.controller;

import academy.kata.PP_3_1_4_Rest.dtos.UserDtoRegistration;
import academy.kata.PP_3_1_4_Rest.dtos.UserDto;
import academy.kata.PP_3_1_4_Rest.service.Dto.UserDtoRegistrationService;
import academy.kata.PP_3_1_4_Rest.service.Dto.UserDtoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {

    private final UserDtoRegistrationService userDtoRegistrationService;
    private final UserDtoService userDtoService;

    public RegistrationController(UserDtoService userDtoService, UserDtoRegistrationService userDtoRegistrationService) {
        this.userDtoRegistrationService = userDtoRegistrationService;
        this.userDtoService = userDtoService;
    }

    //REGISTRATION NEW USER REST
    @PostMapping
    public ResponseEntity<UserDto> registerUser(@RequestBody UserDtoRegistration userDtoRegistration) {
        userDtoRegistrationService.regUser(userDtoRegistration);
        UserDto userDto = userDtoService.findByEmail(userDtoRegistration.getEmail());
        return ResponseEntity.ok(userDto);
    }
}

