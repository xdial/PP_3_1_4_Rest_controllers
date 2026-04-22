package academy.kata.PP_3_1_4_Rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import academy.kata.PP_3_1_4_Rest.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("Select u from User u left join fetch u.roles where u.username=:username")
    public User findByUsername(String username);

    @Query("Select u from User u left join fetch u.roles where u.email=:email")
    public User findByEmail(String email);

    @Query("Select u from User u left join fetch u.roles where u.id=:id")
    public User findById(long id);
}