package academy.kata.PP_3_1_4_Rest.service.Dto;

import academy.kata.PP_3_1_4_Rest.dtos.UserDtoRegistration;
import academy.kata.PP_3_1_4_Rest.dtos.UserDto;

import java.util.List;

public interface UserDtoService {
    public UserDto userName();

    public UserDto findByEmail(String email);

    public UserDto findById(Long id);

    public List<UserDto> findAll();

    public UserDto save(UserDtoRegistration userDto);

    public UserDto update(Long id, UserDtoRegistration updatedUser);

    public void deleteById(Long userId);

}
