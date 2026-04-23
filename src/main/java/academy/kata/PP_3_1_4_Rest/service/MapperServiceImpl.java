package academy.kata.PP_3_1_4_Rest.service;

import academy.kata.PP_3_1_4_Rest.dtos.UserDtoRegistration;
import academy.kata.PP_3_1_4_Rest.dtos.UserDto;
import academy.kata.PP_3_1_4_Rest.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class MapperServiceImpl implements MapperService {

    private final PasswordEncoder passwordEncoder;

    public MapperServiceImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDto toDto(User user) {
        String roles = user.getRoles().stream().map(role -> role.getName()).collect(Collectors.joining(", "));
        return new UserDto(user.getId(),
                user.getUsername(),
                user.getLastname(),
                user.getAge(),
                user.getEmail(),
                roles);
    }

    @Override
    public User toEntity(UserDtoRegistration userDto) {
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setLastname(userDto.getLastname());
        user.setAge(userDto.getAge());
        user.setEmail(userDto.getEmail());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return user;
    }
}
