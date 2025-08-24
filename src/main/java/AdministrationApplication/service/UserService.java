package AdministrationApplication.service;

import AdministrationApplication.entity.Tenant;
import AdministrationApplication.entity.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;
import java.util.Optional;

public interface UserService {

    UserDetails loadUserByUsername(String username);

    Optional<User> findByUsername(String username);

    List<User> findAll();

    Optional<User> findById(Long id);

    User save(User user);

    void delete(Long id);

    User createUserFromTenantWithCredentials(Tenant tenant, String username, String rawPassword);
}
