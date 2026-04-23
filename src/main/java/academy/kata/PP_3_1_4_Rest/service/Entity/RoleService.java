package academy.kata.PP_3_1_4_Rest.service.Entity;

import academy.kata.PP_3_1_4_Rest.model.Role;

import java.util.List;
import java.util.Set;

public interface RoleService {

    public Role findById(Long id);

    public Role findByName(String name);

    public List<Role> findAll();

    public Set<Role> getRoles(List<Long> roleIds);
}
