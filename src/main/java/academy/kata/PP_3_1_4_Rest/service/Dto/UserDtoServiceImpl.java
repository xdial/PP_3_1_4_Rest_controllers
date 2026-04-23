package academy.kata.PP_3_1_4_Rest.service.Dto;

import academy.kata.PP_3_1_4_Rest.dtos.UserDtoRegistration;
import academy.kata.PP_3_1_4_Rest.dtos.UserDto;
import academy.kata.PP_3_1_4_Rest.model.Role;
import academy.kata.PP_3_1_4_Rest.model.User;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserDtoServiceImpl implements academy.kata.PP_3_1_4_Rest.service.Dto.UserDtoService {

    private final academy.kata.PP_3_1_4_Rest.service.Entity.UserService userService;
    private final academy.kata.PP_3_1_4_Rest.service.MapperService mapperService;
    private final academy.kata.PP_3_1_4_Rest.service.Entity.RoleService roleService;


    public UserDtoServiceImpl(academy.kata.PP_3_1_4_Rest.service.Entity.UserService userService, academy.kata.PP_3_1_4_Rest.service.MapperService mapperService, academy.kata.PP_3_1_4_Rest.service.Entity.RoleService roleService) {
        this.userService = userService;
        this.mapperService = mapperService;
        this.roleService = roleService;
    }

    @Override
    public UserDto userName() {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        return findByEmail(userName);
    }

    @Override
    public UserDto findByEmail(String email) {
        User user = userService.findByEmail(email);
        return mapperService.toDto(user);
    }

    @Override
    public UserDto findById(Long id) {
        User user = userService.findById(id);
        return mapperService.toDto(user);
    }

    @Override
    public List<UserDto> findAll() {
        return userService.findAll().stream().map(user -> mapperService.toDto(user)).collect(Collectors.toList());
    }

    //REGISTRATION FROM ADMIN PANEL
    @Override
    public UserDto save(UserDtoRegistration userDto) {
        User userFromDB = userService.findByEmail(userDto.getEmail());
        if (userFromDB != null) {
            throw new RuntimeException("Username already exists");
        }
        userFromDB = mapperService.toEntity(userDto);
        userFromDB.setRoles(roleService.getRoles(userDto.getRoles()));
        userService.save(userFromDB);
        UserDto userDtoFromDB = mapperService.toDto(userService.findByEmail(userDto.getEmail()));
        return userDtoFromDB;
    }

    //UPDATE USER
    @Override
    public UserDto update(Long id, UserDtoRegistration updatedUser) {
        User user = mapperService.toEntity(updatedUser);
        Set<Role> roles = roleService.getRoles(updatedUser.getRoles());
        return mapperService.toDto(userService.update(id, user, roles));
    }

    //DELETE USER REST
    public void deleteById(Long userId) {
        userService.delete(userId);
    }
}
