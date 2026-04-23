package academy.kata.PP_3_1_4_Rest.service;

import academy.kata.PP_3_1_4_Rest.dtos.UserDto;
import academy.kata.PP_3_1_4_Rest.dtos.UserDtoRegistration;
import academy.kata.PP_3_1_4_Rest.model.User;

public interface MapperService {

    public UserDto toDto(User user);

    public User toEntity(UserDtoRegistration userDto);
}
