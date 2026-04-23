package academy.kata.PP_3_1_4_Rest.dtos;

import java.util.Objects;

public class RoleDto {
    private String name;
    private Long id;

    public RoleDto() {
    }

    public RoleDto(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RoleDto roleDto)) return false;
        return Objects.equals(name, roleDto.name) && Objects.equals(id, roleDto.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }
}
