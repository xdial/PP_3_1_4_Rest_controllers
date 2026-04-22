package academy.kata.PP_3_1_4_Rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import academy.kata.PP_3_1_4_Rest.model.User;
import academy.kata.PP_3_1_4_Rest.repository.UserRepository;
import academy.kata.PP_3_1_4_Rest.dtos.UserDto;
import academy.kata.PP_3_1_4_Rest.dtos.UserDtoRegistration;

import java.util.List;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private RoleService roleService;
    private final BCryptPasswordEncoder passwordEncoder;


    @Autowired
    public UserServiceImpl(UserRepository userRepository, RoleService roleService, @Lazy BCryptPasswordEncoder passwordEncoder) {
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

    public UserDto userName() {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        return findByEmail(userName);
    }

    public UserDto findByUsername(String username) {
        User user = userRepository.findByUsername(username);
        return toDto(user);
    }

    public UserDto findByEmail(String email) {
        User user = userRepository.findByEmail(email);
        return toDto(user);
    }

    public UserDto findById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id" + id));
        return toDto(user);
    }

    public List<UserDto> findAll() {
        return userRepository.findAll().stream().map(user -> toDto(user)).collect(Collectors.toList());
    }

    // REGISTRATION FROM ADMIN PANEL REST
    @Transactional
    public UserDto save(UserDtoRegistration userDto) {
        User userFromDB = userRepository.findByEmail(userDto.getEmail());
        if (userFromDB != null) {
            throw new RuntimeException("Username already exists");
        }
        userFromDB = toEntity(userDto);
        userFromDB.setRoles(roleService.getRoles(userDto.getRoles()));
        userRepository.save(userFromDB);
        UserDto userDtoFromDB = toDto(userRepository.findByEmail(userDto.getEmail()));
        return userDtoFromDB;
    }

    //REGISTRATION REST
    @Transactional
    public boolean regUser(UserDtoRegistration user) {
        User userFromDB = userRepository.findByEmail(user.getEmail());
        if (userFromDB != null) {
            return false;
        }
        userFromDB = toEntity(user);
        userFromDB.setRoles(Collections.singleton(roleService.findById(1L)));
        userRepository.save(userFromDB);
        return true;
    }

    //UPDATE USER REST
    @Override
    public UserDto update(Long id, UserDtoRegistration updatedUser) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user = toEntity(updatedUser);
        user.setId(id);
        user.setRoles(roleService.getRoles(updatedUser.getRoles()));
        System.out.println(user.getRoles());
        userRepository.save(user);
        return findById(id);
    }

    //DELETE USER REST
    public void deleteById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException(String.format("User with name: '%s' not found", findById(userId).getUsername())));
        user.getRoles().clear();
        userRepository.delete(user);
    }

    public UserDto toDto(User user) {
        String roles = user.getRoles().stream().map(role -> role.getName()).collect(Collectors.joining(", "));
        return new UserDto(user.getId(),
                user.getUsername(),
                user.getLastname(),
                user.getAge(),
                user.getEmail(),
                roles);
    }

    private User toEntity(UserDtoRegistration userDto) {
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setLastname(userDto.getLastname());
        user.setAge(userDto.getAge());
        user.setEmail(userDto.getEmail());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return user;
    }
}