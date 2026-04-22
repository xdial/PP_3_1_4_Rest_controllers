package academy.kata.PP_3_1_4_Rest.service;

import academy.kata.PP_3_1_4_Rest.dtos.RoleDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import academy.kata.PP_3_1_4_Rest.model.Role;
import academy.kata.PP_3_1_4_Rest.repository.RoleRepository;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Autowired
    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public Role findById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    @Override
    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    @Override
    public List<RoleDto> findAllDto() {
        List<Role> roles = findAll();
        List<RoleDto> roleDtos = new ArrayList<>();
        for (Role role : roles) {
            RoleDto userDto = new RoleDto(role.getId(), role.getName());
            roleDtos.add(userDto);
        }
        return roleDtos;
    }

    @Override
    public Role findByName(String name) {
        return roleRepository.findByName(name);
    }

    @Override
    public Set<Role> getRoles(List<Long> roleIds) {
        Set<Role> roles = roleIds.stream()
                .map(id -> roleRepository.findById(id).get()).collect(Collectors.toSet());
        return roles;
    }
}
