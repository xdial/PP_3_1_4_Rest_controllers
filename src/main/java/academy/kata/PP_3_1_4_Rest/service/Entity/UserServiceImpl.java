package academy.kata.PP_3_1_4_Rest.service.Entity;

import academy.kata.PP_3_1_4_Rest.model.User;
import academy.kata.PP_3_1_4_Rest.model.Role;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import academy.kata.PP_3_1_4_Rest.repository.UserRepository;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements academy.kata.PP_3_1_4_Rest.service.Entity.UserService {

    private UserRepository userRepository;
    private academy.kata.PP_3_1_4_Rest.service.Entity.RoleService roleService;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, academy.kata.PP_3_1_4_Rest.service.Entity.RoleService roleService, @Lazy BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new UsernameNotFoundException(String.format("User with email: '%s' not found", email));
        }
        Set<? extends GrantedAuthority> authorities = user.getRoles().stream()
                .map((role) -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toSet());

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                authorities
        );
    }

    public User findByUsername(String username) {
        User user = userRepository.findByUsername(username);
        return user;
    }

    public User findByEmail(String email) {
        User user = userRepository.findByEmail(email);
        return user;
    }

    public User findById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id" + id));
        return user;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    // REGISTRATION FROM ADMIN PANEL REST
    @Transactional
    public User save(User user) {
        return userRepository.save(user);
    }

    //REGISTRATION REST
    @Transactional
    public boolean regUser(User user) {
        userRepository.save(user);
        return true;
    }

    //UPDATE USER REST
    @Override
    public User update(Long id, User updatedUser, Set<Role> updateRoles) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user = updatedUser;
        user.setId(id);
        user.setRoles(updateRoles);
        userRepository.save(user);
        return findById(id);
    }

    //DELETE USER REST
    public void delete(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException(String.format("User with name: '%s' not found", findById(userId).getUsername())));
        user.getRoles().clear();
        userRepository.delete(user);
    }
}