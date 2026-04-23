package academy.kata.PP_3_1_4_Rest.service.Entity;

import academy.kata.PP_3_1_4_Rest.model.User;
import academy.kata.PP_3_1_4_Rest.model.Role;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;
import java.util.Set;

public interface UserService extends UserDetailsService {

    public UserDetails loadUserByUsername(String username);

    public User findByUsername(String username);

    public User findByEmail(String email);

    public User findById(Long id);

    public List<User> findAll();

    // REGISTRATION FROM ADMIN PANEL
    public User save(User user);

    //REGISTRATION NEW USER
    public boolean regUser(User user);

    //DELETE USER
    public void delete(Long userId);

    //UPDATE USER
    public User update(Long id, User updatedUser, Set<Role> roles);

}
