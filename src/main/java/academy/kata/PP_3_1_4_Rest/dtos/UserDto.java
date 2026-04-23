package academy.kata.PP_3_1_4_Rest.dtos;

import java.util.Objects;

public class UserDto {

    private Long id;
    private String username;
    private String lastname;
    private int age;
    private String email;
    private String roles;

    public UserDto() {
    }

    public UserDto(Long id, String username, String lastname, int age, String email, String roles) {
        this.id = id;
        this.username = username;
        this.lastname = lastname;
        this.age = age;
        this.email = email;
        this.roles = roles;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getLastname() {
        return lastname;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getRoles() {
        return roles;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserDto userDto)) return false;
        return age == userDto.age && Objects.equals(id, userDto.id) && Objects.equals(username, userDto.username) && Objects.equals(lastname, userDto.lastname) && Objects.equals(email, userDto.email) && Objects.equals(roles, userDto.roles);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username, lastname, age, email, roles);
    }

    @Override
    public String toString() {
        return "UserDto{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", lastname='" + lastname + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", roles='" + roles + '\'' +
                '}';
    }
}
