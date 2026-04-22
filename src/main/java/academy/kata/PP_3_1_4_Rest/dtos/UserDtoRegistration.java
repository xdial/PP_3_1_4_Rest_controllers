package academy.kata.PP_3_1_4_Rest.dtos;

import java.util.List;

public class UserDtoRegistration {

    private String username;
    private String lastname;
    private int age;
    private String email;
    private String password;
    private List<Long> roles;

    public UserDtoRegistration() {
    }

    public UserDtoRegistration(String username, String lastname, int age, String email, String password, List<Long> roles) {
        this.username = username;
        this.lastname = lastname;
        this.age = age;
        this.email = email;
        this.password = password;
        this.roles = roles;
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

    public String getPassword() {
        return password;
    }

    public List<Long> getRoles() {
        return roles;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRoles(List<Long> roles) {
        this.roles = roles;
    }
}
