package academy.kata.PP_3_1_4_Rest.service;

import academy.kata.PP_3_1_4_Rest.dtos.UserDtoRegistration;
import academy.kata.PP_3_1_4_Rest.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
public class UserDtoRegistrationServiceImpl implements UserDtoRegistrationService {

    private final MapperService mapperService;
    private final RoleService roleService;
    private final UserService userService;

    public UserDtoRegistrationServiceImpl(MapperService mapperService, RoleService roleService, UserService userService) {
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
