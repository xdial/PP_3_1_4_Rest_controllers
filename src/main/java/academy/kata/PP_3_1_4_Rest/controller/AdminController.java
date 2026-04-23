package academy.kata.PP_3_1_4_Rest.controller;

import academy.kata.PP_3_1_4_Rest.dtos.UserDto;
import academy.kata.PP_3_1_4_Rest.dtos.UserDtoRegistration;
import academy.kata.PP_3_1_4_Rest.dtos.RoleDto;
import academy.kata.PP_3_1_4_Rest.service.Dto.UserDtoService;
import academy.kata.PP_3_1_4_Rest.service.Dto.RoleDtoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
public class AdminController {

    private final UserDtoService userDtoService;
    private final RoleDtoService roleDtoService;

    public AdminController(UserDtoService userDtoService, RoleDtoService roleDtoService) {
        this.userDtoService = userDtoService;
        this.roleDtoService = roleDtoService;
    }

    //GET ADMIN DETAILS
    @GetMapping
    public ResponseEntity<UserDto> getUser() {
        UserDto user = userDtoService.userName();
        return ResponseEntity.ok(user);
    }

    //GET USER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable("id") Long id) {
        UserDto user = userDtoService.findById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    // GET USERS
    @GetMapping("/all")
    public ResponseEntity<List<UserDto>> getUsers() {
        List<UserDto> users = userDtoService.findAll();
        return ResponseEntity.ok(users);
    }

    //GET ROLES
    @GetMapping("/roles")
    public ResponseEntity<List<RoleDto>> getRoles() {
        List<RoleDto> roles = roleDtoService.findAllDto();
        return ResponseEntity.ok(roles);
    }

    //CREATE NEW USER
    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDtoRegistration userDto) {
        try {
            UserDto createdUser = userDtoService.save(userDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    //UPDATE
    @PutMapping(value = "/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable(name = "id") Long id, @RequestBody UserDtoRegistration userDto) {
        UserDto updateUser = userDtoService.update(id, userDto);
        if (updateUser != null) {
            return new ResponseEntity(updateUser, HttpStatus.ACCEPTED);
        }
        UserDto user = userDtoService.findById(id);
        return ResponseEntity.ok(user);
    }

    //DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<UserDto> deleteUserRest(@PathVariable(name = "id") Long id) {
        UserDto user = userDtoService.findById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        userDtoService.deleteById(id);
        return ResponseEntity.ok(user);
    }
}