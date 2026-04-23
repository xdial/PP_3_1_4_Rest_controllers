package academy.kata.PP_3_1_4_Rest.service.Dto;

import academy.kata.PP_3_1_4_Rest.dtos.UserDtoRegistration;
import academy.kata.PP_3_1_4_Rest.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
public class UserDtoRegistrationServiceImpl implements academy.kata.PP_3_1_4_Rest.service.Dto.UserDtoRegistrationService {

    private final academy.kata.PP_3_1_4_Rest.service.MapperService mapperService;
    private final academy.kata.PP_3_1_4_Rest.service.Entity.RoleService roleService;
    private final academy.kata.PP_3_1_4_Rest.service.Entity.UserService userService;

    public UserDtoRegistrationServiceImpl(academy.kata.PP_3_1_4_Rest.service.MapperService mapperService, academy.kata.PP_3_1_4_Rest.service.Entity.RoleService roleService, academy.kata.PP_3_1_4_Rest.service.Entity.UserService userService) {
        this.mapperService = mapperService;
        this.roleService = roleService;
        this.userService = userService;
    }

    //REGISTRATION REST
    @Transactional
    @Override
    public boolean regUser(UserDtoRegistration user) {
        User userFromDB = userService.findByEmail(user.getEmail());
        if (userFromDB != null) {
            return false;
        }
        userFromDB = mapperService.toEntity(user);
        userFromDB.setRoles(Collections.singleton(roleService.findById(1L)));
        userService.regUser(userFromDB);
        return true;
    }
}
