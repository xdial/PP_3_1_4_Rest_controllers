package academy.kata.PP_3_1_4_Rest.service.Dto;

import academy.kata.PP_3_1_4_Rest.dtos.RoleDto;
import academy.kata.PP_3_1_4_Rest.model.Role;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class RoleDtoServiceImpl implements academy.kata.PP_3_1_4_Rest.service.Dto.RoleDtoService {

    private final academy.kata.PP_3_1_4_Rest.service.Entity.RoleService roleService;

    public RoleDtoServiceImpl(academy.kata.PP_3_1_4_Rest.service.Entity.RoleService roleService) {
        this.roleService = roleService;
    }

    @Override
    public List<RoleDto> findAllDto() {
        List<Role> roles = roleService.findAll();
        List<RoleDto> roleDtos = new ArrayList<>();
        for (Role role : roles) {
            RoleDto userDto = new RoleDto(role.getId(), role.getName());
            roleDtos.add(userDto);
        }
        return roleDtos;
    }
}
