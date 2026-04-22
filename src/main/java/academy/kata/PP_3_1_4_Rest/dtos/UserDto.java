package academy.kata.PP_3_1_4_Rest.dtos;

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
