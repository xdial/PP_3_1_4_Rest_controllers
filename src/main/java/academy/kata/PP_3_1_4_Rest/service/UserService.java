package academy.kata.PP_3_1_4_Rest.service;

import academy.kata.PP_3_1_4_Rest.dtos.*;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;


public interface UserService extends UserDetailsService {

    public UserDetails loadUserByUsername(String username);

    public UserDto userName();

    public UserDto findByUsername(String username);

    public UserDto findByEmail(String email);

    public UserDto findById(Long id);

    public List<UserDto> findAll();

    // REGISTRATION FROM ADMIN PANEL
    public UserDto save(UserDtoRegistration user);

    //REGISTRATION NEW USER
    public boolean regUser(UserDtoRegistration user);

    //DELETE USER
    public void deleteById(Long userId);

    //UPDATE USER
    public UserDto update(Long id, UserDtoRegistration updatedUser);

}
